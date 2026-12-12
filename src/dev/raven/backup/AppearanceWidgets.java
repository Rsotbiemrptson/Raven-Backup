package dev.raven.backup;

import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.widget.Switch;

/** Preserve Android's visible themed track; keep the approved Raven thumb colors. */
final class AppearanceWidgets {
 static int dp(Switch view,int value){return Math.round(value*view.getResources().getDisplayMetrics().density);}
 static void styleSwitch(Switch view,int secondary,int accent,int muted){
  GradientDrawable thumb=new GradientDrawable();thumb.setColor(secondary);thumb.setCornerRadius(dp(view,12));thumb.setSize(dp(view,24),dp(view,24));
  view.setThumbDrawable(thumb);view.setSwitchMinWidth(dp(view,44));view.setSwitchPadding(dp(view,8));
  view.setTrackTintList(new ColorStateList(new int[][]{{-android.R.attr.state_enabled},{android.R.attr.state_checked},{}},new int[]{0x33000000|(muted&0xffffff),accent,0x66000000|(muted&0xffffff)}));
  view.setThumbTintList(new ColorStateList(new int[][]{{-android.R.attr.state_enabled},{android.R.attr.state_checked},{}},new int[]{secondary,accent,secondary}));
 }
}
