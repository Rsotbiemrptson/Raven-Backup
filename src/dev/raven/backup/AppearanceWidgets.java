package dev.raven.backup;

import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.widget.Switch;

/** Explicit switch geometry avoids native translucent/accent tracks changing the palette. */
final class AppearanceWidgets {
 static int dp(Switch view,int value){return Math.round(value*view.getResources().getDisplayMetrics().density);}
 static void styleSwitch(Switch view,int page,int secondary,int accent){
  GradientDrawable track=new GradientDrawable();track.setColor(page);track.setCornerRadius(dp(view,12));track.setSize(dp(view,40),dp(view,20));
  GradientDrawable thumb=new GradientDrawable();thumb.setColor(secondary);thumb.setCornerRadius(dp(view,12));thumb.setSize(dp(view,24),dp(view,24));
  view.setTrackDrawable(track);view.setThumbDrawable(thumb);view.setSplitTrack(false);view.setSwitchMinWidth(dp(view,44));view.setSwitchPadding(dp(view,8));
  view.setTrackTintList(ColorStateList.valueOf(page));
  view.setThumbTintList(new ColorStateList(new int[][]{{-android.R.attr.state_enabled},{android.R.attr.state_checked},{}},new int[]{secondary,accent,secondary}));
 }
}
