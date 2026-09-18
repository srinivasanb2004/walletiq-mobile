package com.walletiq.app;

import android.graphics.Color;
import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  @Override
  public void onCreate(Bundle savedInstanceState) {
    getWindow().setStatusBarColor(Color.parseColor("#061A14"));
    getWindow().setNavigationBarColor(Color.parseColor("#061A14"));
    getWindow().setBackgroundDrawableResource(com.walletiq.app.R.color.walletiq_splash_background);
    super.onCreate(savedInstanceState);
    getBridge().getWebView().setBackgroundColor(Color.parseColor("#061A14"));
  }
}
