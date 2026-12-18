package alex.jenkins.plugins;

import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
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

	private static final Pattern NAME_PART = Pattern.compile("[0-9]+|[^0-9]");

	static int compareNames(String left, String right) {
		Matcher a = NAME_PART.matcher(left);
		Matcher b = NAME_PART.matcher(right);
		while (a.find()) {
			if (!b.find()) {
				return 1;
			}
			String x = a.group();
			String y = b.group();
			int result = x.compareTo(y);
			if (result != 0 && isNumber(x) && isNumber(y)) {
				result = new BigInteger(x).compareTo(new BigInteger(y));
			}
			if (result != 0) {
				return result;
			}
		}
		// Break ties such as build02 and build2 deterministically.
		return b.find() ? -1 : left.compareTo(right);
	}

	private static boolean isNumber(String part) {
		return part.charAt(0) >= '0' && part.charAt(0) <= '9';
	}

	static List<String> createTimeSortedList(Map<String, Long> map) {
		List<String> list = new ArrayList<String>();

		Collection<Long> valuesC = map.values();
		List<Long> sortList = new ArrayList<Long>(valuesC);
		Collections.sort(sortList);

		// iterate over sorted values
		for (Long value : sortList) {

			if (map.containsValue(value)) {

				// key with lowest value will be added first
				for (Map.Entry<String, Long> entry : map.entrySet()) {
					if (value.equals(entry.getValue())) {
						list.add(entry.getKey());
					}
				}
			}
		}

		return list;
	}

}
