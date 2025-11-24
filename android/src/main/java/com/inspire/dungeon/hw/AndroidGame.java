/*
 * Inspire-Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Inspire-Dungeon
 * Copyright (C) 2014-2021 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.inspire.dungeon.hw;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.ViewConfiguration;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.backends.android.AndroidApplicationConfiguration;
import com.badlogic.gdx.backends.android.AndroidAudio;
import com.badlogic.gdx.backends.android.AsynchronousAndroidAudio;
import com.huawei.android.sdk.drm.Drm;
import com.huawei.android.sdk.drm.DrmCheckCallback;

import com.inspire.dungeon.ConfirmInterface;
import com.inspire.dungeon.PDSettings;
import com.inspire.dungeon.InspireDungeon;
import com.inspire.dungeon.RequestHandler;
import com.inspire.dungeon.services.news.News;
import com.inspire.dungeon.services.news.NewsImpl;
import com.inspire.dungeon.services.updates.UpdateImpl;
import com.inspire.dungeon.services.updates.Updates;
import com.inspire.dungeonclasses.noosa.Game;
import com.inspire.dungeonclasses.noosa.ui.Button;
import com.inspire.dungeonclasses.utils.FileUtils;


//import com.google.android.gms.ads.MobileAds;
//import com.google.android.gms.ads.AdListener;
//import com.google.android.gms.ads.AdRequest;
//import com.google.android.gms.ads.InterstitialAd;


public class AndroidGame extends AndroidApplication implements RequestHandler {
	
	public static AndroidApplication instance;
	
	private static AndroidPlatformSupport support;

	private static final String DRM_ID = "890007000000000517";
	private static final String DRM_PUBLIC_KEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAjI0WfpBGc450+WweFTDsvL58mHRQNyCFZMeu0mkHCgvSxkPTHya7FIxnRCBi+ctjIGo4eSlijL6T788Q26lkMEi9jtALq1C2iHUV8MXDCMLd/jt/nq0wXAhSBflUOhUEJnlBUxIfMt3928o9hbOQJq5H2ONNueRCO+2J67u1t12HnBNP8HvukOMXYT6wzR4W+YJLlHfV899fLZEVrd5GRwXrK10LJqCnms/woJqCkk6Y6rjYsn449dEkEgXlsk0oUZytIrlTM0YRjRvAgjIg33IbgUmJptWb1EQOh1+8nAhLwc88NqnJI4IQ8+HiFuT2+aJi2FNZ2d12TcP/j0WUVQIDAQAB";

//	private InterstitialAd interstitial;
	
	@Override
	protected void onCreate (Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);

		//there are some things we only need to set up on first launch
		if (instance == null) {

			instance = this;

			try {
				Game.version = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
			} catch (PackageManager.NameNotFoundException e) {
				Game.version = "???";
			}
			try {
				Game.versionCode = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
			} catch (PackageManager.NameNotFoundException e) {
				Game.versionCode = 0;
			}

			if (UpdateImpl.supportsUpdates()) {
				Updates.service = UpdateImpl.getUpdateService();
			}
			if (NewsImpl.supportsNews()) {
				News.service = NewsImpl.getNewsService();
			}

///			Drm.check(this, this.getPackageName(), DRM_ID, DRM_PUBLIC_KEY, new MyDrmCheckCallback());

			FileUtils.setDefaultFileProperties(Files.FileType.Local, "");

			// grab preferences directly using our instance first
			// so that we don't need to rely on Gdx.app, which isn't initialized yet.
			// Note that we use a different prefs name on android for legacy purposes,
			// this is the default prefs filename given to an android app (.xml is automatically added to it)
			PDSettings.set(instance.getPreferences("InspireDungeon"));

		} else {
			instance = this;
		}
		
		//set desired orientation (if it exists) before initializing the app.
		if (PDSettings.landscape() != null) {
			instance.setRequestedOrientation( PDSettings.landscape() ?
					ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE :
					ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT );
		}
		
		AndroidApplicationConfiguration config = new AndroidApplicationConfiguration();
		config.depth = 0;
		if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.ICE_CREAM_SANDWICH_MR1) {
			//use rgb565 on ICS devices for better performance
			config.r = 5;
			config.g = 6;
			config.b = 5;
		}
		
		config.useCompass = false;
		config.useAccelerometer = false;
		
		if (support == null) support = new AndroidPlatformSupport();
		else                 support.reloadGenerators();
		
		support.updateSystemUI();

		Button.longClick = ViewConfiguration.getLongPressTimeout()/1000f;
		
		initialize(new InspireDungeon(support, this), config);
		
	}


/*
	private class MyDrmCheckCallback implements DrmCheckCallback {
		@Override
		public void onCheckSuccess() {
			// Authentication success.

		}
		@Override
		public void onCheckFailed(int errorCode) {
			// Authentication failure.
			// If the input parameter showErrorDialog of the check API is set to true or the default value is used, you are advised to call finish to end the program.
			// If the input parameter showErrorDialog of the check API is set to false, you need to handle the result code. For details, please refer to the result code reference.

		}

		@Override
		public void onCheckFailed(int errorCode, String appStorePkgName) {
			// Authentication failure.
			// Callback API with result codes normalized, in which errorCode specifies the result code, and appStorePkgName specifies the result code source like AppGallery or GameCenter. You can call this API or the API that does not implement result code normalization.
			// If the input parameter showErrorDialog of the check API is set to true or the default value is used, you are advised to call finish to end the program.
			// If the input parameter showErrorDialog of the check API is set to false, you need to handle the result code. For details, please refer to the result code reference.
			finish();
		}
	}
*/


	@Override
	public AndroidAudio createAudio(Context context, AndroidApplicationConfiguration config) {
		return new AsynchronousAndroidAudio(context, config);
	}

	@Override
	protected void onResume() {
		//prevents weird rare cases where the app is running twice
		if (instance != this){
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
				finishAndRemoveTask();
			} else {
				finish();
			}
		}
		super.onResume();
	}

	@Override
	public void onBackPressed() {
		//do nothing, game should catch all back presses
	}

	@Override
	public void onWindowFocusChanged(boolean hasFocus) {
		super.onWindowFocusChanged(hasFocus);
		support.updateSystemUI();
	}
	
	@Override
	public void onMultiWindowModeChanged(boolean isInMultiWindowMode) {
		super.onMultiWindowModeChanged(isInMultiWindowMode);
		support.updateSystemUI();
	}
////////////////////////
	@Override
	public void confirm(final ConfirmInterface confirmInterface) {
		runOnUiThread(new Runnable(){
		@Override
		public void run() {
			AlertDialog.Builder bld;

			if (android.os.Build.VERSION.SDK_INT <= 10) {
				//With default theme looks perfect:
				bld = new AlertDialog.Builder(AndroidGame.this);
			} else {
				//With Holo theme appears the double Dialog:
				bld = new AlertDialog.Builder(new ContextThemeWrapper(AndroidGame.this, android.R.style.Theme_Holo_Dialog_MinWidth));
			}

			//if (interstitial.isLoaded()) {interstitial.show();};////
			//new AlertDialog.Builder(AndroidLauncher.this)
			bld.setIcon(R.drawable.ic_launcher)
					.setTitle("Inspire-Dungeon!")
					.setMessage("Are you sure you want to quit?!")
					.setOnCancelListener(new DialogInterface.OnCancelListener() {


						@Override
						public void onCancel(DialogInterface dialog) {
							confirmInterface.no();
						}
					})
					.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface dialog, int which) {
							confirmInterface.yes();
							dialog.cancel();
						}
					})
					.setNegativeButton("No", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface dialog, int which) {
							confirmInterface.no(); //if (interstitial.isLoaded()) {interstitial.show();};
							dialog.cancel();
						}
					})
					.create().show();
		}
	});
  }

}