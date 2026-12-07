package io.github.cruciblemc.forgegradle.tasks;

import net.minecraftforge.gradle.tasks.abstractutil.EtagDownloadTask;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Internal;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * ForgeGradle's {@link EtagDownloadTask} with its URL tracked as a string: the original marks a
 * {@code java.net.URL} getter {@code @Input}, which Gradle 9 rejects as an unsupported input type.
 */
public class ModernEtagDownloadTask extends EtagDownloadTask {
  @Internal
  @Override
  public URL getUrl() throws MalformedURLException {
    return super.getUrl();
  }

  @Input
  public String getUrlString() throws MalformedURLException {
    return getUrl().toExternalForm();
  }
}
