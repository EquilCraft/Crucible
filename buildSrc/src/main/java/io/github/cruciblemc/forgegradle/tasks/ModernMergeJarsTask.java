package io.github.cruciblemc.forgegradle.tasks;

import com.anatawa12.forge.gradle.separated.SeparatedLauncher;
import net.minecraftforge.gradle.tasks.MergeJarsTask;
import org.gradle.process.ExecOperations;

import javax.inject.Inject;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * ForgeGradle's {@link MergeJarsTask}, run the way its {@link SeparatedLauncher} would, but through
 * {@link ExecOperations}: the launcher calls {@code Project.javaexec}, which Gradle 9 removed.
 */
public abstract class ModernMergeJarsTask extends MergeJarsTask {
  @Inject
  protected abstract ExecOperations getExecOperations();

  @Override
  public void doTask() {
    // Same arguments, in the same order and encoding, as MergeJarsTask hands to SeparatedLauncher.
    List<String> args = new ArrayList<>();
    arg(args, getMergeCfg().getPath());
    arg(args, getClient().getPath());
    arg(args, getServer().getPath());
    arg(args, getMcVersion());
    arg(args, getOutJar().getPath());

    getExecOperations().javaexec(exec -> {
      exec.classpath(getProject().getConfigurations().getByName(SeparatedLauncher.configurationName));
      exec.getMainClass().set("com.anatawa12.forge.gradle.separated.mergeJars.Main");
      exec.args(args);
    });
  }

  // SeparatedLauncher's encoding: "-" + value, or a lone "+" for null.
  private static void arg(List<String> args, String value) {
    args.add(value == null ? "+" : "-" + value);
  }
}
