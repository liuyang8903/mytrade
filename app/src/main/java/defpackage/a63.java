package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import defpackage.oe2;
import defpackage.xs0;
import defpackage.ys0;
import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a63 {
    private static final h63 a;
    private static final bf1 b;
    private static Paint c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends ys0.c {
        private oe2.e a;

        public a(oe2.e eVar) {
            this.a = eVar;
        }

        @Override // ys0.c
        public void a(int i) {
            oe2.e eVar = this.a;
            if (eVar != null) {
                eVar.f(i);
            }
        }

        @Override // ys0.c
        public void b(Typeface typeface) {
            oe2.e eVar = this.a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        g33.c("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            a = new g63();
        } else if (i >= 29) {
            a = new f63();
        } else if (i >= 28) {
            a = new e63();
        } else if (i >= 26) {
            a = new d63();
        } else if (i < 24 || !c63.k()) {
            a = new b63();
        } else {
            a = new c63();
        }
        b = new bf1(16);
        c = null;
        g33.f();
    }

    public static Typeface a(Context context, Typeface typeface, int i) {
        if (context != null) {
            return Typeface.create(typeface, i);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, ys0.b[] bVarArr, int i) {
        g33.c("TypefaceCompat.createFromFontInfo");
        try {
            return a.b(context, cancellationSignal, bVarArr, i);
        } finally {
            g33.f();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i) {
        g33.c("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return a.c(context, cancellationSignal, list, i);
        } finally {
            g33.f();
        }
    }

    public static Typeface d(Context context, xs0.b bVar, Resources resources, int i, String str, int i2, int i3, oe2.e eVar, Handler handler, boolean z) {
        Typeface a2;
        if (bVar instanceof xs0.e) {
            xs0.e eVar2 = (xs0.e) bVar;
            Typeface i4 = i(eVar2);
            if (i4 != null) {
                if (eVar != null) {
                    eVar.d(i4, handler);
                }
                b.d(f(resources, i, str, i2, i3), i4);
                return i4;
            }
            a2 = ys0.c(context, eVar2.b(), i3, !z ? eVar != null : eVar2.a() != 0, z ? eVar2.d() : -1, oe2.e.e(handler), new a(eVar));
        } else {
            a2 = a.a(context, (xs0.c) bVar, resources, i3);
            if (eVar != null) {
                if (a2 != null) {
                    eVar.d(a2, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (a2 != null) {
            b.d(f(resources, i, str, i2, i3), a2);
        }
        return a2;
    }

    public static Typeface e(Context context, Resources resources, int i, String str, int i2, int i3) {
        Typeface e = a.e(context, resources, i, str, i3);
        if (e != null) {
            b.d(f(resources, i, str, i2, i3), e);
        }
        return e;
    }

    private static String f(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface g(Resources resources, int i, String str, int i2, int i3) {
        return (Typeface) b.c(f(resources, i, str, i2, i3));
    }

    public static Typeface h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create != null && !create.equals(create2)) {
                return create;
            }
        }
        return null;
    }

    private static Typeface i(xs0.e eVar) {
        Typeface build;
        Font.Builder fontVariationSettings;
        Font build2;
        FontFamily build3;
        Typeface h;
        String c2 = eVar.c();
        if (!TextUtils.isEmpty(c2) && (h = h(c2)) != null) {
            return h;
        }
        List b2 = eVar.b();
        int i = 0;
        if (b2.size() == 1) {
            return h(((qs0) b2.get(0)).h());
        }
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        for (int i2 = 0; i2 < b2.size(); i2++) {
            if (h(((qs0) b2.get(i2)).h()) == null) {
                return null;
            }
        }
        Typeface.CustomFallbackBuilder customFallbackBuilder = null;
        while (true) {
            if (i >= b2.size()) {
                break;
            }
            qs0 qs0Var = (qs0) b2.get(i);
            if (i == b2.size() - 1 && TextUtils.isEmpty(qs0Var.i())) {
                customFallbackBuilder.setSystemFallback(qs0Var.h());
                break;
            }
            Font j = j(h(qs0Var.h()));
            if (j == null) {
                Log.w("TypefaceCompat", "Unable identify the primary font for " + qs0Var.h() + ". Falling back to provider font.");
                return null;
            }
            if (TextUtils.isEmpty(qs0Var.i())) {
                try {
                    p53.a();
                    q53.a();
                    fontVariationSettings = z53.a(j).setFontVariationSettings(qs0Var.i());
                    build2 = fontVariationSettings.build();
                    build3 = n53.a(build2).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            } else {
                build3 = n53.a(j).build();
            }
            if (customFallbackBuilder == null) {
                customFallbackBuilder = o53.a(build3);
            } else {
                customFallbackBuilder.addCustomFallback(build3);
            }
            i++;
        }
        build = customFallbackBuilder.build();
        return build;
    }

    public static Font j(Typeface typeface) {
        PositionedGlyphs shapeTextRun;
        int glyphCount;
        Font font;
        if (c == null) {
            c = new Paint();
        }
        c.setTextSize(10.0f);
        c.setTypeface(typeface);
        shapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, c);
        glyphCount = shapeTextRun.glyphCount();
        if (glyphCount == 0) {
            return null;
        }
        font = shapeTextRun.getFont(0);
        return font;
    }
}
