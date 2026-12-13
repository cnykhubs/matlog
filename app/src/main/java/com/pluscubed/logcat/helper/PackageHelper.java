package com.pluscubed.logcat.helper;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build;

import com.pluscubed.logcat.util.UtilLogger;

public class PackageHelper {

    private static UtilLogger log = new UtilLogger(PackageHelper.class);

    public static String getVersionName(Context context) {
        try {
            PackageManager pm = context.getPackageManager();
            PackageInfo packageInfo;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                packageInfo = pm.getPackageInfo(context.getPackageName(),
                        PackageManager.PackageInfoFlags.of(0));
            } else {
                packageInfo = pm.getPackageInfo(context.getPackageName(), 0);
            }
            return packageInfo.versionName;
        } catch (NameNotFoundException e) {
            // should never happen
            log.d(e, "unexpected exception");
            return "";
        }
    }

}
