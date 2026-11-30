package me.aap.fermata.util;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;

import androidx.annotation.NonNull;

import me.aap.fermata.FermataApplication;
import me.aap.utils.function.BooleanSupplier;
import me.aap.utils.log.Log;
import me.aap.utils.pref.PreferenceStore;

/** Package detection and shortcuts for the Morphe YouTube app. */
public final class MorpheYoutube {
	public static final String PACKAGE_NAME = "app.morphe.android.youtube";
	public static final PreferenceStore.Pref<BooleanSupplier> OPEN_FROM_YOUTUBE =
			PreferenceStore.Pref.b("OPEN_MORPHE_FROM_YOUTUBE", false);

	private MorpheYoutube() {}

	public static PreferenceStore getPreferenceStore() {
		return FermataApplication.get().getPreferenceStore();
	}

	public static boolean shouldOpenFromYoutube() {
		return getPreferenceStore().getBooleanPref(OPEN_FROM_YOUTUBE);
	}

	public static boolean isInstalled(@NonNull Context ctx) {
		try {
			ctx.getPackageManager().getPackageInfo(PACKAGE_NAME, 0);
			return true;
		} catch (PackageManager.NameNotFoundException ex) {
			return false;
		}
	}

	public static boolean isTelevision(@NonNull Context ctx) {
		return ctx.getPackageManager().hasSystemFeature(PackageManager.FEATURE_LEANBACK) ||
				((ctx.getResources().getConfiguration().uiMode & Configuration.UI_MODE_TYPE_MASK) ==
						Configuration.UI_MODE_TYPE_TELEVISION);
	}

	public static boolean launch(@NonNull Context ctx) {
		try {
			Intent intent = ctx.getPackageManager().getLaunchIntentForPackage(PACKAGE_NAME);
			if (intent == null) return false;
			intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
			ctx.startActivity(intent);
			return true;
		} catch (ActivityNotFoundException | SecurityException | IllegalArgumentException ex) {
			Log.e(ex, "Failed to open Morphe YouTube");
			return false;
		}
	}
}
