package dev.raven.backup;
public final class AppearanceColorsTest {
 public static void main(String[] args){
  int count=0;
  for(int r=0;r<=255;r+=17)for(int g=0;g<=255;g+=17)for(int b=0;b<=255;b+=17){
   int color=0xff000000|(r<<16)|(g<<8)|b;
   if(AppearanceColors.contrast(AppearanceColors.ink(color),color)<4.5)throw new AssertionError("Button contrast");
   for(boolean light:new boolean[]{false,true})for(int surface:new int[]{AppearanceColors.page(light),AppearanceColors.surface(light),AppearanceColors.secondary(light)})
    if(AppearanceColors.contrast(AppearanceColors.readable(color,surface),surface)<4.5)throw new AssertionError("Text contrast");
   count++;
  }
  java.util.Set<Integer> presets=new java.util.HashSet<>();
  if(AppearanceColors.OTHER_APP_ACCENTS.length!=AppearanceColors.OTHER_APP_NAMES.length)throw new AssertionError("Preset labels");
  if(AppearanceColors.OTHER_APP_ACCENTS.length!=6||AppearanceColors.OTHER_APP_ACCENTS[5]!=0xff00BCD4)throw new AssertionError("Sixth shared cyan preset");
  for(int color:AppearanceColors.OTHER_APP_ACCENTS)if(color==AppearanceColors.DEFAULT_ACCENT||!presets.add(color))throw new AssertionError("Preset must be a distinct other-app identity");
  System.out.println("PASS "+count+" accent colors across all six light/dark surfaces; distinct other-app presets");
 }
}
