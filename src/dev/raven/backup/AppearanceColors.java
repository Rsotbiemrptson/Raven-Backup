package dev.raven.backup;
/** Contrast helpers use opaque sRGB colors. */
final class AppearanceColors {
 static final int DEFAULT_ACCENT=0xff64C895;
 // December 12 shared roles: cards/popups match the sidebar, not secondary buttons.
 static int page(boolean light){return light?0xffF5F5F8:0xff131519;}
 static int surface(boolean light){return light?0xffE9EAF0:0xff1F2228;}
 static int secondary(boolean light){return light?0xffFFFFFF:0xff272B32;}
 static int text(boolean light){return light?0xff20232B:0xffF1F2F6;}
 static int muted(boolean light){return light?0xff586171:0xffA9B0BC;}
 static final int[] OTHER_APP_ACCENTS={0xffFB0B24,0xff0070CC,0xffFF8000,0xffF2C94C,0xffA875F5,0xff00BCD4};
 static final String[] OTHER_APP_NAMES={"Raven App Control","Raven Gamepad","Raven System Control","Raven Boot Animation","Raven Stick Control","Future Raven app (cyan)"};
 static double channel(int c){double n=c/255.0;return n<=0.04045?n/12.92:Math.pow((n+0.055)/1.055,2.4);}
 static double luminance(int c){return .2126*channel((c>>16)&255)+.7152*channel((c>>8)&255)+.0722*channel(c&255);}
 static double contrast(int a,int b){double x=luminance(a),y=luminance(b);return (Math.max(x,y)+.05)/(Math.min(x,y)+.05);}
 static int ink(int background){return contrast(0xff000000,background)>=contrast(0xffFFFFFF,background)?0xff000000:0xffFFFFFF;}
 static int readable(int color,int surface){if(contrast(color,surface)>=4.5)return color;int target=luminance(surface)>.5?0:255;for(int i=1;i<=100;i++){float t=i/100f;int r=Math.round(((color>>16)&255)*(1-t)+target*t),g=Math.round(((color>>8)&255)*(1-t)+target*t),b=Math.round((color&255)*(1-t)+target*t);int result=0xff000000|(r<<16)|(g<<8)|b;if(contrast(result,surface)>=4.5)return result;}return target==0?0xff000000:0xffFFFFFF;}
}
