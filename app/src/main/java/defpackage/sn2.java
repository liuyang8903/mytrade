package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import defpackage.u42;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class sn2 {
    public final ColorStateList a;
    public final ColorStateList b;
    public final ColorStateList c;
    public final String d;
    public final int e;
    public final int f;
    public final boolean g;
    public final float h;
    public final float i;
    public final float j;
    public final boolean k;
    public final float l;
    private ColorStateList m;
    private float n;
    private final int o;
    private boolean p = false;
    private Typeface q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends u42.e {
        final /* synthetic */ un2 a;

        a(un2 un2Var) {
            this.a = un2Var;
        }

        @Override // u42.e
        public void f(int i) {
            sn2.this.p = true;
            this.a.a(i);
        }

        @Override // u42.e
        public void g(Typeface typeface) {
            sn2 sn2Var = sn2.this;
            sn2Var.q = Typeface.create(typeface, sn2Var.e);
            sn2.this.p = true;
            this.a.b(sn2.this.q, false);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends un2 {
        final /* synthetic */ Context a;
        final /* synthetic */ TextPaint b;
        final /* synthetic */ un2 c;

        b(Context context, TextPaint textPaint, un2 un2Var) {
            this.a = context;
            this.b = textPaint;
            this.c = un2Var;
        }

        @Override // defpackage.un2
        public void a(int i) {
            this.c.a(i);
        }

        @Override // defpackage.un2
        public void b(Typeface typeface, boolean z) {
            sn2.this.p(this.a, this.b, typeface);
            this.c.b(typeface, z);
        }
    }

    public sn2(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, j22.db);
        l(obtainStyledAttributes.getDimension(j22.eb, 0.0f));
        k(md1.a(context, obtainStyledAttributes, j22.hb));
        this.a = md1.a(context, obtainStyledAttributes, j22.ib);
        this.b = md1.a(context, obtainStyledAttributes, j22.jb);
        this.e = obtainStyledAttributes.getInt(j22.gb, 0);
        this.f = obtainStyledAttributes.getInt(j22.fb, 1);
        int g = md1.g(obtainStyledAttributes, j22.pb, j22.ob);
        this.o = obtainStyledAttributes.getResourceId(g, 0);
        this.d = obtainStyledAttributes.getString(g);
        this.g = obtainStyledAttributes.getBoolean(j22.qb, false);
        this.c = md1.a(context, obtainStyledAttributes, j22.kb);
        this.h = obtainStyledAttributes.getFloat(j22.lb, 0.0f);
        this.i = obtainStyledAttributes.getFloat(j22.mb, 0.0f);
        this.j = obtainStyledAttributes.getFloat(j22.nb, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, j22.w6);
        int i2 = j22.x6;
        this.k = obtainStyledAttributes2.hasValue(i2);
        this.l = obtainStyledAttributes2.getFloat(i2, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.q == null && (str = this.d) != null) {
            this.q = Typeface.create(str, this.e);
        }
        if (this.q == null) {
            int i = this.f;
            if (i == 1) {
                this.q = Typeface.SANS_SERIF;
            } else if (i == 2) {
                this.q = Typeface.SERIF;
            } else if (i != 3) {
                this.q = Typeface.DEFAULT;
            } else {
                this.q = Typeface.MONOSPACE;
            }
            this.q = Typeface.create(this.q, this.e);
        }
    }

    private boolean m(Context context) {
        if (tn2.a()) {
            return true;
        }
        int i = this.o;
        return (i != 0 ? u42.c(context, i) : null) != null;
    }

    public Typeface e() {
        d();
        return this.q;
    }

    public Typeface f(Context context) {
        if (this.p) {
            return this.q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface g = u42.g(context, this.o);
                this.q = g;
                if (g != null) {
                    this.q = Typeface.create(g, this.e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d("TextAppearance", "Error loading font " + this.d, e);
            }
        }
        d();
        this.p = true;
        return this.q;
    }

    public void g(Context context, un2 un2Var) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i = this.o;
        if (i == 0) {
            this.p = true;
        }
        if (this.p) {
            un2Var.b(this.q, true);
            return;
        }
        try {
            u42.i(context, i, new a(un2Var), null);
        } catch (Resources.NotFoundException unused) {
            this.p = true;
            un2Var.a(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.d, e);
            this.p = true;
            un2Var.a(-3);
        }
    }

    public void h(Context context, TextPaint textPaint, un2 un2Var) {
        p(context, textPaint, e());
        g(context, new b(context, textPaint, un2Var));
    }

    public ColorStateList i() {
        return this.m;
    }

    public float j() {
        return this.n;
    }

    public void k(ColorStateList colorStateList) {
        this.m = colorStateList;
    }

    public void l(float f) {
        this.n = f;
    }

    public void n(Context context, TextPaint textPaint, un2 un2Var) {
        o(context, textPaint, un2Var);
        ColorStateList colorStateList = this.m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.j;
        float f2 = this.h;
        float f3 = this.i;
        ColorStateList colorStateList2 = this.c;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(Context context, TextPaint textPaint, un2 un2Var) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            h(context, textPaint, un2Var);
        }
    }

    public void p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface a2 = ft2.a(context, typeface);
        if (a2 != null) {
            typeface = a2;
        }
        textPaint.setTypeface(typeface);
        int i = this.e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.n);
        if (this.k) {
            textPaint.setLetterSpacing(this.l);
        }
    }
}
