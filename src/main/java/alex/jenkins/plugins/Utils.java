package alex.jenkins.plugins;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class Utils {

	private static final Logger LOGGER = Logger.getLogger(Utils.class.getName());

	static boolean isAllowedPath(final String path, final File jenkinsRootDir, FileSystemListParameterGlobalConfiguration testGC) {
		FileSystemListParameterGlobalConfiguration globalConfig;
		// use testing gc
		if (testGC == null) {
			globalConfig = FileSystemListParameterGlobalConfiguration.get();
		} else {
			globalConfig = testGC;
		}
		List<AdditionalBaseDirPath> additionalBaseDirs = globalConfig.getAdditionalBaseDirs();
		Path pathToCheck;
		try {
			// note: check absolute equals realpath is done in callable
			pathToCheck = new File(path).toPath().toAbsolutePath();
			// userContent
			if (globalConfig.isEnabledUserContent() && jenkinsRootDir != null) {
				String userContentPath = jenkinsRootDir.getCanonicalPath() + File.separator + "userContent" + File.separator;
				if (pathToCheck.startsWith(userContentPath)) {
					return true;
				}
			}

			// AllowedPathList
			for (AdditionalBaseDirPath baseDir : additionalBaseDirs) {
				String baseDirCanonical = new File(baseDir.getAdditionalBaseDirPath()).getCanonicalPath() + File.separator;
				if (pathToCheck.startsWith(baseDirCanonical)) {
					return true;
				}
			}
		} catch (IOException e) {
			LOGGER.warning(String.format(Messages.FileSystemListParameterDefinition_PathCheckError(), path));
		}
		return false;
	}

	static List<String> createTimeSortedList(Map<String, Long> map) {
		List<Map.Entry<String, Long>> entries = new ArrayList<>(map.entrySet());

		// oldest first; the sort is stable, so entries with the same date keep the iteration order of the map
		entries.sort(Map.Entry.comparingByValue());

		List<String> list = new ArrayList<>(entries.size());
		for (Map.Entry<String, Long> entry : entries) {
			list.add(entry.getKey());
		}
		return list;
	}

}
