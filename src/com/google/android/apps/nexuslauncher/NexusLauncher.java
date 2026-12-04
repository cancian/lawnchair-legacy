package com.google.android.apps.nexuslauncher;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.android.launcher3.*;
import com.android.launcher3.config.FeatureFlags;
import com.google.android.apps.nexuslauncher.PredictionUiStateManager.Client;
import com.google.android.apps.nexuslauncher.qsb.QsbAnimationController;
import com.google.android.apps.nexuslauncher.reflection.ReflectionClient;
import com.google.android.apps.nexuslauncher.search.ItemInfoUpdateReceiver;

import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;

public class NexusLauncher {
    private final Launcher mLauncher;
    final NexusLauncherCallbacks mCallbacks;
    private final LauncherExterns mExterns;
    private ItemInfoUpdateReceiver mItemInfoUpdateReceiver;
    QsbAnimationController mQsbAnimationController;
    private Handler handler = new Handler(LauncherModel.getUiWorkerLooper());

    public NexusLauncher(NexusLauncherActivity activity) {
        mLauncher = activity;
        mExterns = activity;
        mCallbacks = new NexusLauncherCallbacks();
        mExterns.setLauncherCallbacks(mCallbacks);
    }

    class NexusLauncherCallbacks implements LauncherCallbacks {

        private final Runnable mUpdatePredictionsIfResumed = this::updatePredictionsIfResumed;

        private ItemInfoUpdateReceiver getUpdateReceiver() {
            if (mItemInfoUpdateReceiver == null) {
                mItemInfoUpdateReceiver = new ItemInfoUpdateReceiver(mLauncher, mCallbacks);
            }
            return mItemInfoUpdateReceiver;
        }

        public void bindAllApplications(final ArrayList<AppInfo> list) {
            getUpdateReceiver().di();
            PredictionUiStateManager.getInstance(mLauncher).dispatchOnChange();
            mLauncher.getUserEventDispatcher().updatePredictions();
        }

        public void dump(final String s, final FileDescriptor fileDescriptor, final PrintWriter printWriter, final String[] array) {
        }

        public void finishBindingItems(final boolean b) {
        }

        public boolean handleBackPressed() {
            return false;
        }

        public boolean hasCustomContentToLeft() {
            return false;
        }

        public boolean hasSettings() {
            return true;
        }

        public void onActivityResult(final int n, final int n2, final Intent intent) {
        }

        public void onAttachedToWindow() {
        }

        public void onCreate(final Bundle bundle) {
            mQsbAnimationController = new QsbAnimationController(mLauncher);

            getUpdateReceiver().onCreate();

            PredictionUiStateManager predictionUiStateManager = PredictionUiStateManager.getInstance(mLauncher);
            predictionUiStateManager.setTargetAppsView(mLauncher.getAppsView());
            if (FeatureFlags.REFLECTION_FORCE_OVERVIEW_MODE) {
                predictionUiStateManager.switchClient(Client.OVERVIEW);
            }
        }

        public void onDestroy() {
            getUpdateReceiver().onDestroy();

            PredictionUiStateManager.getInstance(mLauncher).setTargetAppsView(null);
        }

        public void onDetachedFromWindow() {
        }

        @Override
        public void onHomeIntent(boolean internalStateHandled) {
        }

        public void onLauncherProviderChange() {
            ReflectionClient.getInstance(mLauncher).onProviderChanged();
        }

        public void onPause() {
        }

        public void onRequestPermissionsResult(final int n, final String[] array, final int[] array2) {
        }

        public void onResume() {
            Handler handler = mLauncher.getDragLayer().getHandler();
            if (handler != null) {
                handler.removeCallbacks(mUpdatePredictionsIfResumed);
                Utilities.postAsyncCallback(handler, mUpdatePredictionsIfResumed);
            }
        }

        public void onSaveInstanceState(final Bundle bundle) {
        }

        public void onStart() {
        }

        public void onStop() {
        }

        public void onTrimMemory(int n) {
        }

        public boolean startSearch(String s, boolean b, Bundle bundle) {
            View gIcon = mLauncher.findViewById(R.id.g_icon);
            while (gIcon != null && !gIcon.isClickable()) {
                if (gIcon.getParent() instanceof View) {
                    gIcon = (View) gIcon.getParent();
                } else {
                    gIcon = null;
                }
            }
            if (gIcon != null && gIcon.performClick()) {
                return true;
            }
            return false;
        }

        private void updatePredictionsIfResumed() {
            if (mLauncher.hasBeenResumed()) {
                ReflectionClient.getInstance(mLauncher).updatePredictionsNow(
                        FeatureFlags.REFLECTION_FORCE_OVERVIEW_MODE ? Client.OVERVIEW.id : Client.HOME.id);
                handler.post(() -> {
                    mLauncher.getUserEventDispatcher().updatePredictions();
                    mLauncher.getUserEventDispatcher().updateActions();
                });
            }
        }
    }
}
