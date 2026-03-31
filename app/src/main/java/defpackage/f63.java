package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import defpackage.xs0;
import defpackage.ys0;
import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f63 extends h63 {
    private Font i(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int n = n(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int n2 = n(fontStyle, font2.getStyle());
            if (n2 < n) {
                font = font2;
                n = n2;
            }
        }
        return font;
    }

    private Font j(CancellationSignal cancellationSignal, ys0.b bVar, ContentResolver contentResolver) {
        return bVar.i() ? m(bVar) : l(cancellationSignal, bVar, contentResolver);
    }

    private Font l(CancellationSignal cancellationSignal, ys0.b bVar, ContentResolver contentResolver) {
        try {
            ParcelFileDescriptor openFileDescriptor = contentResolver.openFileDescriptor(bVar.e(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor == null) {
                    return null;
                }
                openFileDescriptor.close();
                return null;
            }
            try {
                Font.Builder ttcIndex = new Font.Builder(openFileDescriptor).setWeight(bVar.g()).setSlant(bVar.h() ? 1 : 0).setTtcIndex(bVar.d());
                if (!TextUtils.isEmpty(bVar.f())) {
                    ttcIndex.setFontVariationSettings(bVar.f());
                }
                Font build = ttcIndex.build();
                openFileDescriptor.close();
                return build;
            } finally {
            }
        } catch (IOException e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    private static int n(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // defpackage.h63
    public Typeface a(Context context, xs0.c cVar, Resources resources, int i) {
        try {
            FontFamily.Builder builder = null;
            for (xs0.d dVar : cVar.a()) {
                try {
                    Font build = new Font.Builder(resources, dVar.b()).setWeight(dVar.e()).setSlant(dVar.f() ? 1 : 0).setTtcIndex(dVar.c()).setFontVariationSettings(dVar.d()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(i(build2, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // defpackage.h63
    public Typeface b(Context context, CancellationSignal cancellationSignal, ys0.b[] bVarArr, int i) {
        try {
            FontFamily k = k(cancellationSignal, bVarArr, context.getContentResolver());
            if (k == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(k).setStyle(i(k, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // defpackage.h63
    public Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily k = k(cancellationSignal, (ys0.b[]) list.get(0), contentResolver);
            if (k == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(k);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily k2 = k(cancellationSignal, (ys0.b[]) list.get(i2), contentResolver);
                if (k2 != null) {
                    customFallbackBuilder.addCustomFallback(k2);
                }
            }
            return customFallbackBuilder.setStyle(i(k, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // defpackage.h63
    public Typeface e(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font build = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // defpackage.h63
    protected ys0.b h(ys0.b[] bVarArr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    protected FontFamily k(CancellationSignal cancellationSignal, ys0.b[] bVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (ys0.b bVar : bVarArr) {
            Font j = j(cancellationSignal, bVar, contentResolver);
            if (j != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(j);
                } else {
                    builder.addFont(j);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    protected Font m(ys0.b bVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }
}
