from PIL import Image
import os

ico = Image.open('favicon.ico')
print('source size:', ico.size, 'frames:', getattr(ico, 'n_frames', 1))

# 选最大帧
max_img = ico
if getattr(ico, 'n_frames', 1) > 1:
    best = ico
    best_area = 0
    for i in range(ico.n_frames):
        ico.seek(i)
        if ico.size[0] * ico.size[1] > best_area:
            best_area = ico.size[0] * ico.size[1]
            best = ico.copy()
    max_img = best

img = max_img.convert('RGBA')
print('using size:', img.size)

base = 'android/app/src/main/res'
dims = {
    'mipmap-mdpi': 48,
    'mipmap-hdpi': 72,
    'mipmap-xhdpi': 96,
    'mipmap-xxhdpi': 144,
    'mipmap-xxxhdpi': 192,
}
for folder, sz in dims.items():
    d = os.path.join(base, folder)
    os.makedirs(d, exist_ok=True)
    r = img.resize((sz, sz), Image.LANCZOS)
    r.save(os.path.join(d, 'ic_launcher.png'))
    r.save(os.path.join(d, 'ic_launcher_round.png'))
    print(f'{folder}: {sz}x{sz} ok')
print('done')
