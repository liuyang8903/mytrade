package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import defpackage.jp2;
import defpackage.kp2;
import defpackage.lp2;
import java.util.BitSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class yi1 extends Drawable implements mp2 {
    private static final String R = "yi1";
    static final jp2 S = jp2.a().q(0, 0.0f).m();
    private static final Paint T;
    private static final e[] U;
    private final Paint A;
    private final Paint B;
    private final hp2 C;
    private final kp2.b D;
    private final kp2 E;
    private PorterDuffColorFilter F;
    private PorterDuffColorFilter G;
    private int H;
    private final RectF I;
    private boolean J;
    private boolean K;
    private jp2 L;
    private ks2 M;
    js2[] N;
    private float[] O;
    private float[] P;
    private d Q;
    private final jp2.c m;
    private c n;
    private final lp2.g[] o;
    private final lp2.g[] p;
    private final BitSet q;
    private boolean r;
    private boolean s;
    private final Matrix t;
    private final Path u;
    private final Path v;
    private final RectF w;
    private final RectF x;
    private final Region y;
    private final Region z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements jp2.c {
        a() {
        }

        @Override // jp2.c
        public c90 a(c90 c90Var) {
            return c90Var instanceof sd2 ? c90Var : new y3(-yi1.this.M(), c90Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements kp2.b {
        b() {
        }

        @Override // kp2.b
        public void a(lp2 lp2Var, Matrix matrix, int i) {
            yi1.this.q.set(i, lp2Var.e());
            yi1.this.o[i] = lp2Var.f(matrix);
        }

        @Override // kp2.b
        public void b(lp2 lp2Var, Matrix matrix, int i) {
            yi1.this.q.set(i + 4, lp2Var.e());
            yi1.this.p[i] = lp2Var.f(matrix);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface d {
        void a(float f);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class e extends hr0 {
        private final int b;

        e(int i) {
            super("cornerSizeAtIndex" + i);
            this.b = i;
        }

        @Override // defpackage.hr0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(yi1 yi1Var) {
            if (yi1Var.O != null) {
                return yi1Var.O[this.b];
            }
            return 0.0f;
        }

        @Override // defpackage.hr0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(yi1 yi1Var, float f) {
            if (yi1Var.O == null || yi1Var.O[this.b] == f) {
                return;
            }
            yi1Var.O[this.b] = f;
            if (yi1Var.Q != null) {
                yi1Var.Q.a(yi1Var.B());
            }
            yi1Var.invalidateSelf();
        }
    }

    static {
        int i = 0;
        Paint paint = new Paint(1);
        T = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        U = new e[4];
        while (true) {
            e[] eVarArr = U;
            if (i >= eVarArr.length) {
                return;
            }
            eVarArr[i] = new e(i);
            i++;
        }
    }

    public yi1() {
        this(new jp2());
    }

    private RectF A() {
        this.x.set(z());
        float M = M();
        this.x.inset(M, M);
        return this.x;
    }

    private boolean A0() {
        PorterDuffColorFilter porterDuffColorFilter = this.F;
        PorterDuffColorFilter porterDuffColorFilter2 = this.G;
        c cVar = this.n;
        this.F = p(cVar.h, cVar.i, this.A, true);
        c cVar2 = this.n;
        this.G = p(cVar2.g, cVar2.i, this.B, false);
        c cVar3 = this.n;
        if (cVar3.v) {
            this.C.d(cVar3.h.getColorForState(getState(), 0));
        }
        return (sx1.a(porterDuffColorFilter, this.F) && sx1.a(porterDuffColorFilter2, this.G)) ? false : true;
    }

    private void B0() {
        float S2 = S();
        this.n.s = (int) Math.ceil(0.75f * S2);
        this.n.t = (int) Math.ceil(S2 * 0.25f);
        A0();
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float M() {
        if (V()) {
            return this.B.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean T() {
        c cVar = this.n;
        int i = cVar.r;
        if (i == 1 || cVar.s <= 0) {
            return false;
        }
        return i == 2 || d0();
    }

    private boolean U() {
        Paint.Style style = this.n.w;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean V() {
        Paint.Style style = this.n.w;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.B.getStrokeWidth() > 0.0f;
    }

    private void X() {
        super.invalidateSelf();
    }

    private void a0(Canvas canvas) {
        if (T()) {
            canvas.save();
            c0(canvas);
            if (!this.J) {
                s(canvas);
                canvas.restore();
                return;
            }
            int width = (int) (this.I.width() - getBounds().width());
            int height = (int) (this.I.height() - getBounds().height());
            if (width < 0 || height < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap createBitmap = Bitmap.createBitmap(((int) this.I.width()) + (this.n.s * 2) + width, ((int) this.I.height()) + (this.n.s * 2) + height, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            float f = (getBounds().left - this.n.s) - width;
            float f2 = (getBounds().top - this.n.s) - height;
            canvas2.translate(-f, -f2);
            s(canvas2);
            canvas.drawBitmap(createBitmap, f, f2, (Paint) null);
            createBitmap.recycle();
            canvas.restore();
        }
    }

    private static int b0(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    private void c0(Canvas canvas) {
        canvas.translate(H(), I());
    }

    private PorterDuffColorFilter j(Paint paint, boolean z) {
        if (!z) {
            return null;
        }
        int color = paint.getColor();
        int q = q(color);
        this.H = q;
        if (q != color) {
            return new PorterDuffColorFilter(q, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void k(RectF rectF, Path path) {
        l(rectF, path);
        if (this.n.k != 1.0f) {
            this.t.reset();
            Matrix matrix = this.t;
            float f = this.n.k;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.t);
        }
        path.computeBounds(this.I, true);
    }

    private float m(RectF rectF, jp2 jp2Var, float[] fArr) {
        if (fArr == null) {
            if (jp2Var.v(rectF)) {
                return jp2Var.r().a(rectF);
            }
            return -1.0f;
        }
        if (fj1.a(fArr) && jp2Var.u()) {
            return fArr[0];
        }
        return -1.0f;
    }

    private void n() {
        z0();
        this.E.f(this.L, this.P, this.n.l, A(), null, this.v);
    }

    private PorterDuffColorFilter o(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = q(colorForState);
        }
        this.H = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter p(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? j(paint, z) : o(colorStateList, mode, z);
    }

    public static yi1 r(Context context, float f, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(pi1.c(context, m92.p, yi1.class.getSimpleName()));
        }
        yi1 yi1Var = new yi1();
        yi1Var.W(context);
        yi1Var.i0(colorStateList);
        yi1Var.h0(f);
        return yi1Var;
    }

    private void s(Canvas canvas) {
        if (this.q.cardinality() > 0) {
            Log.w(R, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.n.t != 0) {
            canvas.drawPath(this.u, this.C.c());
        }
        for (int i = 0; i < 4; i++) {
            this.o[i].a(this.C, this.n.s, canvas);
            this.p[i].a(this.C, this.n.s, canvas);
        }
        if (this.J) {
            int H = H();
            int I = I();
            canvas.translate(-H, -I);
            canvas.drawPath(this.u, T);
            canvas.translate(H, I);
        }
    }

    private void t(Canvas canvas) {
        u(canvas, this.A, this.u, this.n.a, this.O, z());
    }

    private void u(Canvas canvas, Paint paint, Path path, jp2 jp2Var, float[] fArr, RectF rectF) {
        float m = m(rectF, jp2Var, fArr);
        if (m < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f = m * this.n.l;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    private boolean w0(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.n.e == null || color2 == (colorForState2 = this.n.e.getColorForState(iArr, (color2 = this.A.getColor())))) {
            z = false;
        } else {
            this.A.setColor(colorForState2);
            z = true;
        }
        if (this.n.f == null || color == (colorForState = this.n.f.getColorForState(iArr, (color = this.B.getColor())))) {
            return z;
        }
        this.B.setColor(colorForState);
        return true;
    }

    private void x0(int[] iArr) {
        y0(iArr, false);
    }

    private void y0(int[] iArr, boolean z) {
        RectF z2 = z();
        if (this.n.b == null || z2.isEmpty()) {
            return;
        }
        boolean z3 = z | (this.M == null);
        if (this.O == null) {
            this.O = new float[4];
        }
        jp2 d2 = this.n.b.d(iArr);
        for (int i = 0; i < 4; i++) {
            float a2 = this.E.h(i, d2).a(z2);
            if (z3) {
                this.O[i] = a2;
            }
            js2 js2Var = this.N[i];
            if (js2Var != null) {
                js2Var.o(a2);
                if (z3) {
                    this.N[i].t();
                }
            }
        }
        if (z3) {
            invalidateSelf();
        }
    }

    private void z0() {
        this.L = K().z(this.m);
        float[] fArr = this.O;
        if (fArr == null) {
            this.P = null;
            return;
        }
        if (this.P == null) {
            this.P = new float[fArr.length];
        }
        float M = M();
        int i = 0;
        while (true) {
            float[] fArr2 = this.O;
            if (i >= fArr2.length) {
                return;
            }
            this.P[i] = Math.max(0.0f, fArr2[i] - M);
            i++;
        }
    }

    public float B() {
        float a2;
        float a3;
        float[] fArr = this.O;
        if (fArr != null) {
            a2 = (fArr[3] + fArr[2]) - fArr[1];
            a3 = fArr[0];
        } else {
            RectF z = z();
            a2 = (this.E.h(3, K()).a(z) + this.E.h(2, K()).a(z)) - this.E.h(1, K()).a(z);
            a3 = this.E.h(0, K()).a(z);
        }
        return (a2 - a3) / 2.0f;
    }

    public float C() {
        return this.n.p;
    }

    public ColorStateList D() {
        return this.n.e;
    }

    public float E() {
        return this.n.l;
    }

    public float F() {
        return this.n.o;
    }

    public int G() {
        return this.H;
    }

    public int H() {
        c cVar = this.n;
        return (int) (cVar.t * Math.sin(Math.toRadians(cVar.u)));
    }

    public int I() {
        c cVar = this.n;
        return (int) (cVar.t * Math.cos(Math.toRadians(cVar.u)));
    }

    public int J() {
        return this.n.s;
    }

    public jp2 K() {
        return this.n.a;
    }

    public ColorStateList L() {
        return this.n.f;
    }

    public float N() {
        return this.n.m;
    }

    public ColorStateList O() {
        return this.n.h;
    }

    public float P() {
        float[] fArr = this.O;
        return fArr != null ? fArr[3] : this.n.a.r().a(z());
    }

    public float Q() {
        float[] fArr = this.O;
        return fArr != null ? fArr[0] : this.n.a.t().a(z());
    }

    public float R() {
        return this.n.q;
    }

    public float S() {
        return C() + R();
    }

    public void W(Context context) {
        this.n.c = new pj0(context);
        B0();
    }

    public boolean Y() {
        pj0 pj0Var = this.n.c;
        return pj0Var != null && pj0Var.e();
    }

    public boolean Z() {
        if (this.n.a.v(z())) {
            return true;
        }
        float[] fArr = this.O;
        return fArr != null && fj1.a(fArr) && this.n.a.u();
    }

    public boolean d0() {
        return (Z() || this.u.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.A.setColorFilter(this.F);
        int alpha = this.A.getAlpha();
        this.A.setAlpha(b0(alpha, this.n.n));
        this.B.setColorFilter(this.G);
        this.B.setStrokeWidth(this.n.m);
        int alpha2 = this.B.getAlpha();
        this.B.setAlpha(b0(alpha2, this.n.n));
        if (U()) {
            if (this.r) {
                k(z(), this.u);
                this.r = false;
            }
            a0(canvas);
            t(canvas);
        }
        if (V()) {
            if (this.s) {
                n();
                this.s = false;
            }
            w(canvas);
        }
        this.A.setAlpha(alpha);
        this.B.setAlpha(alpha2);
    }

    public void e0(float f) {
        setShapeAppearanceModel(this.n.a.x(f));
    }

    public void f0(c90 c90Var) {
        setShapeAppearanceModel(this.n.a.y(c90Var));
    }

    public void g0(ks2 ks2Var) {
        if (this.M == ks2Var) {
            return;
        }
        this.M = ks2Var;
        int i = 0;
        while (true) {
            js2[] js2VarArr = this.N;
            if (i >= js2VarArr.length) {
                y0(getState(), true);
                invalidateSelf();
                return;
            } else {
                if (js2VarArr[i] == null) {
                    js2VarArr[i] = new js2(this, U[i]);
                }
                this.N[i].s(new ks2().f(ks2Var.a()).h(ks2Var.c()));
                i++;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.n.n;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.n.r == 2) {
            return;
        }
        RectF z = z();
        if (z.isEmpty()) {
            return;
        }
        float m = m(z, this.n.a, this.O);
        if (m >= 0.0f) {
            outline.setRoundRect(getBounds(), m * this.n.l);
            return;
        }
        if (this.r) {
            k(z, this.u);
            this.r = false;
        }
        ai0.l(outline, this.u);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.n.j;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.y.set(getBounds());
        k(z(), this.u);
        this.z.setPath(this.u, this.y);
        this.y.op(this.z, Region.Op.DIFFERENCE);
        return this.y;
    }

    public void h0(float f) {
        c cVar = this.n;
        if (cVar.p != f) {
            cVar.p = f;
            B0();
        }
    }

    public void i0(ColorStateList colorStateList) {
        c cVar = this.n;
        if (cVar.e != colorStateList) {
            cVar.e = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.r = true;
        this.s = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.n.h;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.n.g;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.n.f;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.n.e;
        if (colorStateList4 != null && colorStateList4.isStateful()) {
            return true;
        }
        rt2 rt2Var = this.n.b;
        return rt2Var != null && rt2Var.f();
    }

    public void j0(float f) {
        c cVar = this.n;
        if (cVar.l != f) {
            cVar.l = f;
            this.r = true;
            this.s = true;
            invalidateSelf();
        }
    }

    public void k0(d dVar) {
        this.Q = dVar;
    }

    protected final void l(RectF rectF, Path path) {
        kp2 kp2Var = this.E;
        c cVar = this.n;
        kp2Var.f(cVar.a, this.O, cVar.l, rectF, this.D, path);
    }

    public void l0(int i, int i2, int i3, int i4) {
        c cVar = this.n;
        if (cVar.j == null) {
            cVar.j = new Rect();
        }
        this.n.j.set(i, i2, i3, i4);
        invalidateSelf();
    }

    public void m0(Paint.Style style) {
        this.n.w = style;
        X();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.n = new c(this.n);
        return this;
    }

    public void n0(float f) {
        c cVar = this.n;
        if (cVar.o != f) {
            cVar.o = f;
            B0();
        }
    }

    public void o0(boolean z) {
        this.J = z;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.r = true;
        this.s = true;
        super.onBoundsChange(rect);
        if (this.n.b != null && !rect.isEmpty()) {
            y0(getState(), this.K);
        }
        this.K = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable, b03.b
    protected boolean onStateChange(int[] iArr) {
        if (this.n.b != null) {
            x0(iArr);
        }
        boolean z = w0(iArr) || A0();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public void p0(int i) {
        this.C.d(i);
        this.n.v = false;
        X();
    }

    protected int q(int i) {
        float S2 = S() + F();
        pj0 pj0Var = this.n.c;
        return pj0Var != null ? pj0Var.c(i, S2) : i;
    }

    public void q0(int i) {
        c cVar = this.n;
        if (cVar.r != i) {
            cVar.r = i;
            X();
        }
    }

    public void r0(rt2 rt2Var) {
        c cVar = this.n;
        if (cVar.b != rt2Var) {
            cVar.b = rt2Var;
            y0(getState(), true);
            invalidateSelf();
        }
    }

    public void s0(float f, int i) {
        v0(f);
        u0(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        c cVar = this.n;
        if (cVar.n != i) {
            cVar.n = i;
            X();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.n.d = colorFilter;
        X();
    }

    @Override // defpackage.mp2
    public void setShapeAppearanceModel(jp2 jp2Var) {
        c cVar = this.n;
        cVar.a = jp2Var;
        cVar.b = null;
        this.O = null;
        this.P = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.n.h = colorStateList;
        A0();
        X();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.n;
        if (cVar.i != mode) {
            cVar.i = mode;
            A0();
            X();
        }
    }

    public void t0(float f, ColorStateList colorStateList) {
        v0(f);
        u0(colorStateList);
    }

    public void u0(ColorStateList colorStateList) {
        c cVar = this.n;
        if (cVar.f != colorStateList) {
            cVar.f = colorStateList;
            onStateChange(getState());
        }
    }

    protected void v(Canvas canvas, Paint paint, Path path, RectF rectF) {
        u(canvas, paint, path, this.n.a, this.O, rectF);
    }

    public void v0(float f) {
        this.n.m = f;
        invalidateSelf();
    }

    protected void w(Canvas canvas) {
        u(canvas, this.B, this.v, this.L, this.P, A());
    }

    public float x() {
        float[] fArr = this.O;
        return fArr != null ? fArr[2] : this.n.a.j().a(z());
    }

    public float y() {
        float[] fArr = this.O;
        return fArr != null ? fArr[1] : this.n.a.l().a(z());
    }

    protected RectF z() {
        this.w.set(getBounds());
        return this.w;
    }

    public yi1(Context context, AttributeSet attributeSet, int i, int i2) {
        this(jp2.e(context, attributeSet, i, i2).m());
    }

    public yi1(jp2 jp2Var) {
        this(new c(jp2Var, null));
    }

    protected yi1(c cVar) {
        kp2 kp2Var;
        this.m = new a();
        this.o = new lp2.g[4];
        this.p = new lp2.g[4];
        this.q = new BitSet(8);
        this.t = new Matrix();
        this.u = new Path();
        this.v = new Path();
        this.w = new RectF();
        this.x = new RectF();
        this.y = new Region();
        this.z = new Region();
        Paint paint = new Paint(1);
        this.A = paint;
        Paint paint2 = new Paint(1);
        this.B = paint2;
        this.C = new hp2();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            kp2Var = kp2.l();
        } else {
            kp2Var = new kp2();
        }
        this.E = kp2Var;
        this.I = new RectF();
        this.J = true;
        this.K = true;
        this.N = new js2[4];
        this.n = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        A0();
        w0(getState());
        this.D = new b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class c extends Drawable.ConstantState {
        jp2 a;
        rt2 b;
        pj0 c;
        ColorFilter d;
        ColorStateList e;
        ColorStateList f;
        ColorStateList g;
        ColorStateList h;
        PorterDuff.Mode i;
        Rect j;
        float k;
        float l;
        float m;
        int n;
        float o;
        float p;
        float q;
        int r;
        int s;
        int t;
        int u;
        boolean v;
        Paint.Style w;

        public c(jp2 jp2Var, pj0 pj0Var) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = PorterDuff.Mode.SRC_IN;
            this.j = null;
            this.k = 1.0f;
            this.l = 1.0f;
            this.n = 255;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0.0f;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 0;
            this.v = false;
            this.w = Paint.Style.FILL_AND_STROKE;
            this.a = jp2Var;
            this.c = pj0Var;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            yi1 yi1Var = new yi1(this);
            yi1Var.r = true;
            yi1Var.s = true;
            return yi1Var;
        }

        public c(c cVar) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = PorterDuff.Mode.SRC_IN;
            this.j = null;
            this.k = 1.0f;
            this.l = 1.0f;
            this.n = 255;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0.0f;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 0;
            this.v = false;
            this.w = Paint.Style.FILL_AND_STROKE;
            this.a = cVar.a;
            this.b = cVar.b;
            this.c = cVar.c;
            this.m = cVar.m;
            this.d = cVar.d;
            this.e = cVar.e;
            this.f = cVar.f;
            this.i = cVar.i;
            this.h = cVar.h;
            this.n = cVar.n;
            this.k = cVar.k;
            this.t = cVar.t;
            this.r = cVar.r;
            this.v = cVar.v;
            this.l = cVar.l;
            this.o = cVar.o;
            this.p = cVar.p;
            this.q = cVar.q;
            this.s = cVar.s;
            this.u = cVar.u;
            this.g = cVar.g;
            this.w = cVar.w;
            if (cVar.j != null) {
                this.j = new Rect(cVar.j);
            }
        }
    }
}
