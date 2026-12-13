from pathlib import Path
from PIL import Image
root=Path(__file__).resolve().parents[1];art=root/'artwork';res=root/'res/drawable-nodpi'
foreground=Image.alpha_composite(Image.open(art/'backup-symbol.png').convert('RGBA'),Image.open(art/'raven-master-green.png').convert('RGBA'))
launcher=Image.alpha_composite(Image.open(art/'launcher-tile.png').convert('RGBA'),foreground)
foreground.save(res/'raven_in_app.png');launcher.save(res/'raven_selected.png');launcher.resize((512,512),Image.Resampling.LANCZOS).save(res/'raven_legacy.png')
for path in root.glob('res/drawable-*dpi/raven_foreground.png'):
 size=Image.open(path).size;foreground.resize(size,Image.Resampling.LANCZOS).save(path)
(root/'docs/images').mkdir(exist_ok=True);launcher.save(root/'docs/images/icon.png')
