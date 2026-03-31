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
import defpackage.aa2;
import defpackage.fa2;
import defpackage.n92;
import defpackage.u92;
import defpackage.z20;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class g {
    private static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    private static g c;
    private v a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements v.f {
        private final int[] a = {fa2.R, fa2.P, fa2.a};
        private final int[] b = {fa2.o, fa2.B, fa2.t, fa2.p, fa2.q, fa2.s, fa2.r};
        private final int[] c = {fa2.O, fa2.Q, fa2.k, fa2.K, fa2.L, fa2.M, fa2.N};
        private final int[] d = {fa2.w, fa2.i, fa2.v};
        private final int[] e = {fa2.J, fa2.S};
        private final int[] f = {fa2.c, fa2.g, fa2.d, fa2.h};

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
            int c = a0.c(context, n92.t);
            return new ColorStateList(new int[][]{a0.b, a0.e, a0.c, a0.i}, new int[]{a0.b(context, n92.r), z20.g(c, i), z20.g(c, i), i});
        }

        private ColorStateList i(Context context) {
            return h(context, a0.c(context, n92.q));
        }

        private ColorStateList j(Context context) {
            return h(context, a0.c(context, n92.r));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i = n92.x;
            ColorStateList e = a0.e(context, i);
            if (e == null || !e.isStateful()) {
                iArr[0] = a0.b;
                iArr2[0] = a0.b(context, i);
                iArr[1] = a0.f;
                iArr2[1] = a0.c(context, n92.s);
                iArr[2] = a0.i;
                iArr2[2] = a0.c(context, i);
            } else {
                int[] iArr3 = a0.b;
                iArr[0] = iArr3;
                iArr2[0] = e.getColorForState(iArr3, 0);
                iArr[1] = a0.f;
                iArr2[1] = a0.c(context, n92.s);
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
            Drawable j = vVar.j(context, fa2.F);
            Drawable j2 = vVar.j(context, fa2.G);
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

        /* JADX WARN: Removed duplicated region for block: B:12:0x0065 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0050  */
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
                int r8 = defpackage.n92.u
            L11:
                r1 = r0
                r5 = r2
            L13:
                r0 = r4
                goto L4e
            L15:
                int[] r1 = r6.c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L20
                int r8 = defpackage.n92.s
                goto L11
            L20:
                int[] r1 = r6.d
                boolean r1 = r6.f(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r0 = r4
                r8 = r5
            L30:
                r5 = r2
                goto L4e
            L32:
                int r1 = defpackage.fa2.u
                if (r8 != r1) goto L45
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r5 = r0
                r0 = r8
                r8 = r1
                r1 = r5
                goto L30
            L45:
                int r1 = defpackage.fa2.l
                if (r8 != r1) goto L4a
                goto L2d
            L4a:
                r1 = r0
                r8 = r3
                r5 = r8
                goto L13
            L4e:
                if (r5 == 0) goto L65
                android.graphics.drawable.Drawable r9 = r9.mutate()
                int r7 = androidx.appcompat.widget.a0.c(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.g.e(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L64
                r9.setAlpha(r0)
            L64:
                return r2
            L65:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.g.a.a(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.v.f
        public PorterDuff.Mode b(int i) {
            if (i == fa2.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.v.f
        public Drawable c(v vVar, Context context, int i) {
            if (i == fa2.j) {
                return new LayerDrawable(new Drawable[]{vVar.j(context, fa2.i), vVar.j(context, fa2.k)});
            }
            if (i == fa2.y) {
                return l(vVar, context, aa2.g);
            }
            if (i == fa2.x) {
                return l(vVar, context, aa2.h);
            }
            if (i == fa2.z) {
                return l(vVar, context, aa2.i);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.v.f
        public ColorStateList d(Context context, int i) {
            if (i == fa2.m) {
                return a7.a(context, u92.e);
            }
            if (i == fa2.I) {
                return a7.a(context, u92.h);
            }
            if (i == fa2.H) {
                return k(context);
            }
            if (i == fa2.f) {
                return j(context);
            }
            if (i == fa2.b) {
                return g(context);
            }
            if (i == fa2.e) {
                return i(context);
            }
            if (i == fa2.D || i == fa2.E) {
                return a7.a(context, u92.g);
            }
            if (f(this.b, i)) {
                return a0.e(context, n92.u);
            }
            if (f(this.e, i)) {
                return a7.a(context, u92.d);
            }
            if (f(this.f, i)) {
                return a7.a(context, u92.c);
            }
            if (i == fa2.A) {
                return a7.a(context, u92.f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.v.f
        public boolean e(Context context, int i, Drawable drawable) {
            if (i == fa2.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i2 = n92.u;
                m(findDrawableByLayerId, a0.c(context, i2), g.b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), a0.c(context, i2), g.b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), a0.c(context, n92.s), g.b);
                return true;
            }
            if (i != fa2.y && i != fa2.x && i != fa2.z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), a0.b(context, n92.u), g.b);
            Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i3 = n92.s;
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
