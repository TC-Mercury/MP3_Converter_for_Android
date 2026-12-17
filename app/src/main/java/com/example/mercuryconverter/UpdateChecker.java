package com.example.mercuryconverter;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.util.Log;

import androidx.appcompat.app.AlertDialog;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class UpdateChecker {
    private static final String TAG = "UpdateChecker";
    private static final String GITHUB_OWNER = "TC-Mercury";
    private static final String GITHUB_REPO = "MP3_Converter_for_Android";
    private static final String LATEST_RELEASE_API =
            "https://api.github.com/repos/" + GITHUB_OWNER + "/" + GITHUB_REPO + "/releases/latest";

    public static void checkForUpdate(Activity activity) {
        if (DownloadStateHolder.isAppUpdateChecked) return;

        new Thread(() -> {
            HttpURLConnection conn = null;
            try {
                URL url = new URL(LATEST_RELEASE_API);
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setRequestProperty("Accept", "application/vnd.github+json");
                conn.setRequestProperty("User-Agent", "MercuryConverter-Android");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);

                if (conn.getResponseCode() != HttpURLConnection.HTTP_OK) return;
                DownloadStateHolder.isAppUpdateChecked = true;

                StringBuilder response = new StringBuilder();
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                }

                JSONObject release = new JSONObject(response.toString());
                String latestTag = release.optString("tag_name", "");
                String downloadUrl = release.optString("html_url", "");

                JSONArray assets = release.optJSONArray("assets");
                if (assets != null) {
                    for (int i = 0; i < assets.length(); i++) {
                        JSONObject asset = assets.getJSONObject(i);
                        String assetName = asset.optString("name", "");
                        if (assetName.endsWith(".apk")) {
                            String apkUrl = asset.optString("browser_download_url", "");
                            if (!apkUrl.isEmpty()) {
                                downloadUrl = apkUrl;
                                break;
                            }
                        }
                    }
                }

                PackageInfo pInfo = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0);
                String currentVersion = pInfo.versionName;

                if (isNewerVersion(latestTag, currentVersion) && !downloadUrl.isEmpty()) {
                    final String finalUrl = downloadUrl;
                    final String displayVersion = latestTag;
                    activity.runOnUiThread(() -> showUpdateDialog(activity, displayVersion, finalUrl));
                }

            } catch (Exception e) {
                Log.d(TAG, "Update check skipped: " + e.getMessage());
            } finally {
                if (conn != null) conn.disconnect();
            }
        }).start();
    }

    private static void showUpdateDialog(Activity activity, String newVersion, String downloadUrl) {
        if (activity.isFinishing() || activity.isDestroyed()) return;

        new AlertDialog.Builder(activity)
                .setTitle(R.string.update_available_title)
                .setMessage(activity.getString(R.string.update_available_message, newVersion))
                .setPositiveButton(R.string.action_update, (dialog, which) -> {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(downloadUrl));
                    activity.startActivity(browserIntent);
                })
                .setNegativeButton(R.string.action_later, null)
                .show();
    }

    private static boolean isNewerVersion(String latest, String current) {
        if (latest == null || current == null || latest.isEmpty()) return false;

        String cleanLatest = latest.replaceFirst("^[vV]", "").split("-")[0];
        String cleanCurrent = current.replaceFirst("^[vV]", "").split("-")[0];

        String[] latestParts = cleanLatest.split("\\.");
        String[] currentParts = cleanCurrent.split("\\.");
        int maxLen = Math.max(latestParts.length, currentParts.length);

        for (int i = 0; i < maxLen; i++) {
            int l = (i < latestParts.length) ? parseIntSafe(latestParts[i]) : 0;
            int c = (i < currentParts.length) ? parseIntSafe(currentParts[i]) : 0;
            if (l > c) return true;
            if (l < c) return false;
        }
        return false;
    }

    private static int parseIntSafe(String part) {
        try {
            return Integer.parseInt(part.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}