package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.v;
import defpackage.a7;
import defpackage.d02;
import defpackage.k02;
import defpackage.q02;
import defpackage.v02;
import defpackage.z10;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class g {
    private static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    private static g c;
    private v a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements v.f {
        private final int[] a = {v02.R, v02.P, v02.a};
        private final int[] b = {v02.o, v02.B, v02.t, v02.p, v02.q, v02.s, v02.r};
        private final int[] c = {v02.O, v02.Q, v02.k, v02.K, v02.L, v02.M, v02.N};
        private final int[] d = {v02.w, v02.i, v02.v};
        private final int[] e = {v02.J, v02.S};
        private final int[] f = {v02.c, v02.g, v02.d, v02.h};

        a() {
        }

        private boolean f(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i) {
            int c = a0.c(context, d02.t);
            return new ColorStateList(new int[][]{a0.b, a0.e, a0.c, a0.i}, new int[]{a0.b(context, d02.r), z10.g(c, i), z10.g(c, i), i});
        }

        private ColorStateList i(Context context) {
            return h(context, a0.c(context, d02.q));
        }

        private ColorStateList j(Context context) {
            return h(context, a0.c(context, d02.r));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i = d02.w;
            ColorStateList e = a0.e(context, i);
            if (e == null || !e.isStateful()) {
                iArr[0] = a0.b;
                iArr2[0] = a0.b(context, i);
                iArr[1] = a0.f;
                iArr2[1] = a0.c(context, d02.s);
                iArr[2] = a0.i;
                iArr2[2] = a0.c(context, i);
            } else {
                int[] iArr3 = a0.b;
                iArr[0] = iArr3;
                iArr2[0] = e.getColorForState(iArr3, 0);
                iArr[1] = a0.f;
                iArr2[1] = a0.c(context, d02.s);
                iArr[2] = a0.i;
                iArr2[2] = e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(v vVar, Context context, int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable j = vVar.j(context, v02.F);
            Drawable j2 = vVar.j(context, v02.G);
            if ((j instanceof BitmapDrawable) && j.getIntrinsicWidth() == dimensionPixelSize && j.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) j;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                j.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j.draw(canvas);
                bitmapDrawable = new BitmapDrawable(createBitmap);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((j2 instanceof BitmapDrawable) && j2.getIntrinsicWidth() == dimensionPixelSize && j2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) j2;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                j2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i, PorterDuff.Mode mode) {
            Drawable mutate = drawable.mutate();
            if (mode == null) {
                mode = g.b;
            }
            mutate.setColorFilter(g.e(i, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0067 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0052  */
        @Override // androidx.appcompat.widget.v.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean a(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.g.a()
                int[] r1 = r6.a
                boolean r1 = r6.f(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = defpackage.d02.u
            L11:
                r1 = r0
            L12:
                r0 = -1
                r5 = 1
                goto L50
            L15:
                int[] r1 = r6.c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L20
                int r8 = defpackage.d02.s
                goto L11
            L20:
                int[] r1 = r6.d
                boolean r1 = r6.f(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r8 = 16842801(0x1010031, float:2.3693695E-38)
                goto L12
            L32:
                int r1 = defpackage.v02.u
                if (r8 != r1) goto L47
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r1 = r0
                r5 = 1
                r0 = r8
                r8 = 16842800(0x1010030, float:2.3693693E-38)
                goto L50
            L47:
                int r1 = defpackage.v02.l
                if (r8 != r1) goto L4c
                goto L2d
            L4c:
                r1 = r0
                r8 = 0
                r0 = -1
                r5 = 0
            L50:
                if (r5 == 0) goto L67
                android.graphics.drawable.Drawable r9 = r9.mutate()
                int r7 = androidx.appcompat.widget.a0.c(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.g.e(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L66
                r9.setAlpha(r0)
            L66:
                return r2
            L67:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.g.a.a(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.v.f
        public PorterDuff.Mode b(int i) {
            if (i == v02.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.v.f
        public Drawable c(v vVar, Context context, int i) {
            if (i == v02.j) {
                return new LayerDrawable(new Drawable[]{vVar.j(context, v02.i), vVar.j(context, v02.k)});
            }
            if (i == v02.y) {
                return l(vVar, context, q02.g);
            }
            if (i == v02.x) {
                return l(vVar, context, q02.h);
            }
            if (i == v02.z) {
                return l(vVar, context, q02.i);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.v.f
        public ColorStateList d(Context context, int i) {
            if (i == v02.m) {
                return a7.a(context, k02.e);
            }
            if (i == v02.I) {
                return a7.a(context, k02.h);
            }
            if (i == v02.H) {
                return k(context);
            }
            if (i == v02.f) {
                return j(context);
            }
            if (i == v02.b) {
                return g(context);
            }
            if (i == v02.e) {
                return i(context);
            }
            if (i == v02.D || i == v02.E) {
                return a7.a(context, k02.g);
            }
            if (f(this.b, i)) {
                return a0.e(context, d02.u);
            }
            if (f(this.e, i)) {
                return a7.a(context, k02.d);
            }
            if (f(this.f, i)) {
                return a7.a(context, k02.c);
            }
            if (i == v02.A) {
                return a7.a(context, k02.f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.v.f
        public boolean e(Context context, int i, Drawable drawable) {
            if (i == v02.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i2 = d02.u;
                m(findDrawableByLayerId, a0.c(context, i2), g.b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), a0.c(context, i2), g.b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), a0.c(context, d02.s), g.b);
                return true;
            }
            if (i != v02.y && i != v02.x && i != v02.z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), a0.b(context, d02.u), g.b);
            Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i3 = d02.s;
            m(findDrawableByLayerId2, a0.c(context, i3), g.b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), a0.c(context, i3), g.b);
            return true;
        }
    }

    public static synchronized g b() {
        g gVar;
        synchronized (g.class) {
            try {
                if (c == null) {
                    h();
                }
                gVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter l;
        synchronized (g.class) {
            l = v.l(i, mode);
        }
        return l;
    }

    public static synchronized void h() {
        synchronized (g.class) {
            if (c == null) {
                g gVar = new g();
                c = gVar;
                gVar.a = v.h();
                c.a.u(new a());
            }
        }
    }

    static void i(Drawable drawable, c0 c0Var, int[] iArr) {
        v.w(drawable, c0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i) {
        return this.a.j(context, i);
    }

    synchronized Drawable d(Context context, int i, boolean z) {
        return this.a.k(context, i, z);
    }

    synchronized ColorStateList f(Context context, int i) {
        return this.a.m(context, i);
    }

    public synchronized void g(Context context) {
        this.a.s(context);
    }
}
