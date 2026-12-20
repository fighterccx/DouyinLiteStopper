
package com.example.douyinlitestopper;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = new Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS
        );

        intent.setData(Uri.parse(
            "package:com.ss.android.ugc.aweme.lite"
        ));

        startActivity(intent);
        finish();
    }
}
