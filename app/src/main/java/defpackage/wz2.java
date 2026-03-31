package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import android.util.Xml;
import defpackage.oe2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class wz2 {
    public final ColorStateList a;
    public final ColorStateList b;
    public final ColorStateList c;
    public final String d;
    public String e;
    public final int f;
    public final int g;
    public final boolean h;
    public final float i;
    public final float j;
    public final float k;
    public final boolean l;
    public final float m;
    private ColorStateList n;
    private float o;
    private final int p;
    private boolean q = false;
    private boolean r = false;
    private Typeface s;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends oe2.e {
        final /* synthetic */ yz2 a;

        a(yz2 yz2Var) {
            this.a = yz2Var;
        }

        @Override // oe2.e
        public void f(int i) {
            wz2.this.q = true;
            this.a.a(i);
        }

        @Override // oe2.e
        public void g(Typeface typeface) {
            wz2 wz2Var = wz2.this;
            wz2Var.s = Typeface.create(typeface, wz2Var.f);
            wz2.this.q = true;
            this.a.b(wz2.this.s, false);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends yz2 {
        final /* synthetic */ Context a;
        final /* synthetic */ TextPaint b;
        final /* synthetic */ yz2 c;

        b(Context context, TextPaint textPaint, yz2 yz2Var) {
            this.a = context;
            this.b = textPaint;
            this.c = yz2Var;
        }

        @Override // defpackage.yz2
        public void a(int i) {
            this.c.a(i);
        }

        @Override // defpackage.yz2
        public void b(Typeface typeface, boolean z) {
            wz2.this.r(this.a, this.b, typeface);
            this.c.b(typeface, z);
        }
    }

    public wz2(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, fc2.c3);
        o(obtainStyledAttributes.getDimension(fc2.d3, 0.0f));
        n(xi1.a(context, obtainStyledAttributes, fc2.g3));
        this.a = xi1.a(context, obtainStyledAttributes, fc2.h3);
        this.b = xi1.a(context, obtainStyledAttributes, fc2.i3);
        this.f = obtainStyledAttributes.getInt(fc2.f3, 0);
        this.g = obtainStyledAttributes.getInt(fc2.e3, 1);
        int g = xi1.g(obtainStyledAttributes, fc2.p3, fc2.n3);
        this.p = obtainStyledAttributes.getResourceId(g, 0);
        this.d = obtainStyledAttributes.getString(g);
        this.h = obtainStyledAttributes.getBoolean(fc2.r3, false);
        this.c = xi1.a(context, obtainStyledAttributes, fc2.j3);
        this.i = obtainStyledAttributes.getFloat(fc2.k3, 0.0f);
        this.j = obtainStyledAttributes.getFloat(fc2.l3, 0.0f);
        this.k = obtainStyledAttributes.getFloat(fc2.m3, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, tb2.w6);
        int i2 = tb2.x6;
        this.l = obtainStyledAttributes2.hasValue(i2);
        this.m = obtainStyledAttributes2.getFloat(i2, 0.0f);
        if (Build.VERSION.SDK_INT >= 26) {
            this.e = obtainStyledAttributes2.getString(xi1.g(obtainStyledAttributes2, tb2.A6, tb2.y6));
        }
        obtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.s == null && (str = this.d) != null) {
            this.s = Typeface.create(str, this.f);
        }
        if (this.s == null) {
            int i = this.g;
            if (i == 1) {
                this.s = Typeface.SANS_SERIF;
            } else if (i == 2) {
                this.s = Typeface.SERIF;
            } else if (i != 3) {
                this.s = Typeface.DEFAULT;
            } else {
                this.s = Typeface.MONOSPACE;
            }
            this.s = Typeface.create(this.s, this.f);
        }
    }

    private Typeface i(Context context) {
        Typeface create;
        if (this.r) {
            return null;
        }
        this.r = true;
        String m = m(context, this.p);
        if (m == null || (create = Typeface.create(m, 0)) == Typeface.DEFAULT) {
            return null;
        }
        return Typeface.create(create, this.f);
    }

    private boolean l(Context context) {
        if (xz2.a()) {
            f(context);
            return true;
        }
        if (this.q) {
            return true;
        }
        int i = this.p;
        if (i == 0) {
            return false;
        }
        Typeface c = oe2.c(context, i);
        if (c != null) {
            this.s = c;
            this.q = true;
            return true;
        }
        Typeface i2 = i(context);
        if (i2 == null) {
            return false;
        }
        this.s = i2;
        this.q = true;
        return true;
    }

    private static String m(Context context, int i) {
        Resources resources = context.getResources();
        if (i != 0 && resources.getResourceTypeName(i).equals("font")) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                while (xml.getEventType() != 1) {
                    if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), ac2.h);
                        String string = obtainAttributes.getString(ac2.p);
                        obtainAttributes.recycle();
                        return string;
                    }
                    xml.next();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public Typeface e() {
        d();
        return this.s;
    }

    public Typeface f(Context context) {
        if (this.q) {
            return this.s;
        }
        if (!context.isRestricted()) {
            try {
                Typeface g = oe2.g(context, this.p);
                this.s = g;
                if (g != null) {
                    this.s = Typeface.create(g, this.f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d("TextAppearance", "Error loading font " + this.d, e);
            }
        }
        d();
        this.q = true;
        return this.s;
    }

    public void g(Context context, yz2 yz2Var) {
        if (!l(context)) {
            d();
        }
        int i = this.p;
        if (i == 0) {
            this.q = true;
        }
        if (this.q) {
            yz2Var.b(this.s, true);
            return;
        }
        try {
            oe2.i(context, i, new a(yz2Var), null);
        } catch (Resources.NotFoundException unused) {
            this.q = true;
            yz2Var.a(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.d, e);
            this.q = true;
            yz2Var.a(-3);
        }
    }

    public void h(Context context, TextPaint textPaint, yz2 yz2Var) {
        r(context, textPaint, e());
        g(context, new b(context, textPaint, yz2Var));
    }

    public ColorStateList j() {
        return this.n;
    }

    public float k() {
        return this.o;
    }

    public void n(ColorStateList colorStateList) {
        this.n = colorStateList;
    }

    public void o(float f) {
        this.o = f;
    }

    public void p(Context context, TextPaint textPaint, yz2 yz2Var) {
        q(context, textPaint, yz2Var);
        ColorStateList colorStateList = this.n;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.k;
        float f2 = this.i;
        float f3 = this.j;
        ColorStateList colorStateList2 = this.c;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void q(Context context, TextPaint textPaint, yz2 yz2Var) {
        Typeface typeface;
        if (l(context) && this.q && (typeface = this.s) != null) {
            r(context, textPaint, typeface);
        } else {
            h(context, textPaint, yz2Var);
        }
    }

    public void r(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface a2 = n63.a(context, typeface);
        if (a2 != null) {
            typeface = a2;
        }
        textPaint.setTypeface(typeface);
        int i = this.f & (~typeface.getStyle());
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.o);
        if (Build.VERSION.SDK_INT >= 26) {
            textPaint.setFontVariationSettings(this.e);
        }
        if (this.l) {
            textPaint.setLetterSpacing(this.m);
        }
    }
}
