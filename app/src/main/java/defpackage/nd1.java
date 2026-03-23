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
import defpackage.he2;
import defpackage.ie2;
import defpackage.je2;
import java.util.BitSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class nd1 extends Drawable implements up2, ke2 {
    private static final String J = "nd1";
    private static final Paint K;
    private final Paint A;
    private final fe2 B;
    private final ie2.b C;
    private final ie2 D;
    private PorterDuffColorFilter E;
    private PorterDuffColorFilter F;
    private int G;
    private final RectF H;
    private boolean I;
    private c m;
    private final je2.g[] n;
    private final je2.g[] o;
    private final BitSet p;
    private boolean q;
    private final Matrix r;
    private final Path s;
    private final Path t;
    private final RectF u;
    private final RectF v;
    private final Region w;
    private final Region x;
    private he2 y;
    private final Paint z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ie2.b {
        a() {
        }

        @Override // ie2.b
        public void a(je2 je2Var, Matrix matrix, int i) {
            nd1.this.p.set(i, je2Var.e());
            nd1.this.n[i] = je2Var.f(matrix);
        }

        @Override // ie2.b
        public void b(je2 je2Var, Matrix matrix, int i) {
            nd1.this.p.set(i + 4, je2Var.e());
            nd1.this.o[i] = je2Var.f(matrix);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements he2.c {
        final /* synthetic */ float a;

        b(float f) {
            this.a = f;
        }

        @Override // he2.c
        public w70 a(w70 w70Var) {
            return w70Var instanceof z32 ? w70Var : new e4(this.a, w70Var);
        }
    }

    static {
        Paint paint = new Paint(1);
        K = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public nd1() {
        this(new he2());
    }

    private float G() {
        if (P()) {
            return this.A.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean N() {
        c cVar = this.m;
        int i = cVar.q;
        if (i == 1 || cVar.r <= 0) {
            return false;
        }
        return i == 2 || X();
    }

    private boolean O() {
        Paint.Style style = this.m.v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean P() {
        Paint.Style style = this.m.v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.A.getStrokeWidth() > 0.0f;
    }

    private void R() {
        super.invalidateSelf();
    }

    private void U(Canvas canvas) {
        if (N()) {
            canvas.save();
            W(canvas);
            if (!this.I) {
                n(canvas);
                canvas.restore();
                return;
            }
            int width = (int) (this.H.width() - getBounds().width());
            int height = (int) (this.H.height() - getBounds().height());
            if (width < 0 || height < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap createBitmap = Bitmap.createBitmap(((int) this.H.width()) + (this.m.r * 2) + width, ((int) this.H.height()) + (this.m.r * 2) + height, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            float f = (getBounds().left - this.m.r) - width;
            float f2 = (getBounds().top - this.m.r) - height;
            canvas2.translate(-f, -f2);
            n(canvas2);
            canvas.drawBitmap(createBitmap, f, f2, (Paint) null);
            createBitmap.recycle();
            canvas.restore();
        }
    }

    private static int V(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    private void W(Canvas canvas) {
        canvas.translate(B(), C());
    }

    private PorterDuffColorFilter f(Paint paint, boolean z) {
        if (!z) {
            return null;
        }
        int color = paint.getColor();
        int l = l(color);
        this.G = l;
        if (l != color) {
            return new PorterDuffColorFilter(l, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.m.j != 1.0f) {
            this.r.reset();
            Matrix matrix = this.r;
            float f = this.m.j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.r);
        }
        path.computeBounds(this.H, true);
    }

    private void i() {
        he2 y = E().y(new b(-G()));
        this.y = y;
        this.D.e(y, this.m.k, v(), this.t);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = l(colorForState);
        }
        this.G = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? f(paint, z) : j(colorStateList, mode, z);
    }

    public static nd1 m(Context context, float f, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(gd1.c(context, c02.w, nd1.class.getSimpleName()));
        }
        nd1 nd1Var = new nd1();
        nd1Var.Q(context);
        nd1Var.b0(colorStateList);
        nd1Var.a0(f);
        return nd1Var;
    }

    private void n(Canvas canvas) {
        if (this.p.cardinality() > 0) {
            Log.w(J, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.m.s != 0) {
            canvas.drawPath(this.s, this.B.c());
        }
        for (int i = 0; i < 4; i++) {
            this.n[i].a(this.B, this.m.r, canvas);
            this.o[i].a(this.B, this.m.r, canvas);
        }
        if (this.I) {
            int B = B();
            int C = C();
            canvas.translate(-B, -C);
            canvas.drawPath(this.s, K);
            canvas.translate(B, C);
        }
    }

    private boolean n0(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.m.d == null || color2 == (colorForState2 = this.m.d.getColorForState(iArr, (color2 = this.z.getColor())))) {
            z = false;
        } else {
            this.z.setColor(colorForState2);
            z = true;
        }
        if (this.m.e == null || color == (colorForState = this.m.e.getColorForState(iArr, (color = this.A.getColor())))) {
            return z;
        }
        this.A.setColor(colorForState);
        return true;
    }

    private void o(Canvas canvas) {
        p(canvas, this.z, this.s, this.m.a, u());
    }

    private boolean o0() {
        PorterDuffColorFilter porterDuffColorFilter = this.E;
        PorterDuffColorFilter porterDuffColorFilter2 = this.F;
        c cVar = this.m;
        this.E = k(cVar.g, cVar.h, this.z, true);
        c cVar2 = this.m;
        this.F = k(cVar2.f, cVar2.h, this.A, false);
        c cVar3 = this.m;
        if (cVar3.u) {
            this.B.d(cVar3.g.getColorForState(getState(), 0));
        }
        return (tp1.a(porterDuffColorFilter, this.E) && tp1.a(porterDuffColorFilter2, this.F)) ? false : true;
    }

    private void p(Canvas canvas, Paint paint, Path path, he2 he2Var, RectF rectF) {
        if (!he2Var.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float a2 = he2Var.t().a(rectF) * this.m.k;
            canvas.drawRoundRect(rectF, a2, a2, paint);
        }
    }

    private void p0() {
        float M = M();
        this.m.r = (int) Math.ceil(0.75f * M);
        this.m.s = (int) Math.ceil(M * 0.25f);
        o0();
        R();
    }

    private RectF v() {
        this.v.set(u());
        float G = G();
        this.v.inset(G, G);
        return this.v;
    }

    public int A() {
        return this.G;
    }

    public int B() {
        c cVar = this.m;
        return (int) (cVar.s * Math.sin(Math.toRadians(cVar.t)));
    }

    public int C() {
        c cVar = this.m;
        return (int) (cVar.s * Math.cos(Math.toRadians(cVar.t)));
    }

    public int D() {
        return this.m.r;
    }

    public he2 E() {
        return this.m.a;
    }

    public ColorStateList F() {
        return this.m.e;
    }

    public float H() {
        return this.m.l;
    }

    public ColorStateList I() {
        return this.m.g;
    }

    public float J() {
        return this.m.a.r().a(u());
    }

    public float K() {
        return this.m.a.t().a(u());
    }

    public float L() {
        return this.m.p;
    }

    public float M() {
        return w() + L();
    }

    public void Q(Context context) {
        this.m.b = new ch0(context);
        p0();
    }

    public boolean S() {
        ch0 ch0Var = this.m.b;
        return ch0Var != null && ch0Var.e();
    }

    public boolean T() {
        return this.m.a.u(u());
    }

    public boolean X() {
        return (T() || this.s.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void Y(float f) {
        setShapeAppearanceModel(this.m.a.w(f));
    }

    public void Z(w70 w70Var) {
        setShapeAppearanceModel(this.m.a.x(w70Var));
    }

    public void a0(float f) {
        c cVar = this.m;
        if (cVar.o != f) {
            cVar.o = f;
            p0();
        }
    }

    public void b0(ColorStateList colorStateList) {
        c cVar = this.m;
        if (cVar.d != colorStateList) {
            cVar.d = colorStateList;
            onStateChange(getState());
        }
    }

    public void c0(float f) {
        c cVar = this.m;
        if (cVar.k != f) {
            cVar.k = f;
            this.q = true;
            invalidateSelf();
        }
    }

    public void d0(int i, int i2, int i3, int i4) {
        c cVar = this.m;
        if (cVar.i == null) {
            cVar.i = new Rect();
        }
        this.m.i.set(i, i2, i3, i4);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.z.setColorFilter(this.E);
        int alpha = this.z.getAlpha();
        this.z.setAlpha(V(alpha, this.m.m));
        this.A.setColorFilter(this.F);
        this.A.setStrokeWidth(this.m.l);
        int alpha2 = this.A.getAlpha();
        this.A.setAlpha(V(alpha2, this.m.m));
        if (this.q) {
            i();
            g(u(), this.s);
            this.q = false;
        }
        U(canvas);
        if (O()) {
            o(canvas);
        }
        if (P()) {
            r(canvas);
        }
        this.z.setAlpha(alpha);
        this.A.setAlpha(alpha2);
    }

    public void e0(Paint.Style style) {
        this.m.v = style;
        R();
    }

    public void f0(float f) {
        c cVar = this.m;
        if (cVar.n != f) {
            cVar.n = f;
            p0();
        }
    }

    public void g0(boolean z) {
        this.I = z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.m.m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.m.q == 2) {
            return;
        }
        if (T()) {
            outline.setRoundRect(getBounds(), J() * this.m.k);
        } else {
            g(u(), this.s);
            xf0.l(outline, this.s);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.m.i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.w.set(getBounds());
        g(u(), this.s);
        this.x.setPath(this.s, this.w);
        this.w.op(this.x, Region.Op.DIFFERENCE);
        return this.w;
    }

    protected final void h(RectF rectF, Path path) {
        ie2 ie2Var = this.D;
        c cVar = this.m;
        ie2Var.d(cVar.a, cVar.k, rectF, this.C, path);
    }

    public void h0(int i) {
        this.B.d(i);
        this.m.u = false;
        R();
    }

    public void i0(int i) {
        c cVar = this.m;
        if (cVar.q != i) {
            cVar.q = i;
            R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.q = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.m.g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.m.f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.m.e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.m.d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    public void j0(float f, int i) {
        m0(f);
        l0(ColorStateList.valueOf(i));
    }

    public void k0(float f, ColorStateList colorStateList) {
        m0(f);
        l0(colorStateList);
    }

    protected int l(int i) {
        float M = M() + z();
        ch0 ch0Var = this.m.b;
        return ch0Var != null ? ch0Var.c(i, M) : i;
    }

    public void l0(ColorStateList colorStateList) {
        c cVar = this.m;
        if (cVar.e != colorStateList) {
            cVar.e = colorStateList;
            onStateChange(getState());
        }
    }

    public void m0(float f) {
        this.m.l = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.m = new c(this.m);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.q = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, xn2.b
    protected boolean onStateChange(int[] iArr) {
        boolean z = n0(iArr) || o0();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    protected void q(Canvas canvas, Paint paint, Path path, RectF rectF) {
        p(canvas, paint, path, this.m.a, rectF);
    }

    protected void r(Canvas canvas) {
        p(canvas, this.A, this.t, this.y, v());
    }

    public float s() {
        return this.m.a.j().a(u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        c cVar = this.m;
        if (cVar.m != i) {
            cVar.m = i;
            R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.m.c = colorFilter;
        R();
    }

    @Override // defpackage.ke2
    public void setShapeAppearanceModel(he2 he2Var) {
        this.m.a = he2Var;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.m.g = colorStateList;
        o0();
        R();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.m;
        if (cVar.h != mode) {
            cVar.h = mode;
            o0();
            R();
        }
    }

    public float t() {
        return this.m.a.l().a(u());
    }

    protected RectF u() {
        this.u.set(getBounds());
        return this.u;
    }

    public float w() {
        return this.m.o;
    }

    public ColorStateList x() {
        return this.m.d;
    }

    public float y() {
        return this.m.k;
    }

    public float z() {
        return this.m.n;
    }

    public nd1(Context context, AttributeSet attributeSet, int i, int i2) {
        this(he2.e(context, attributeSet, i, i2).m());
    }

    public nd1(he2 he2Var) {
        this(new c(he2Var, null));
    }

    protected nd1(c cVar) {
        ie2 ie2Var;
        this.n = new je2.g[4];
        this.o = new je2.g[4];
        this.p = new BitSet(8);
        this.r = new Matrix();
        this.s = new Path();
        this.t = new Path();
        this.u = new RectF();
        this.v = new RectF();
        this.w = new Region();
        this.x = new Region();
        Paint paint = new Paint(1);
        this.z = paint;
        Paint paint2 = new Paint(1);
        this.A = paint2;
        this.B = new fe2();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            ie2Var = ie2.k();
        } else {
            ie2Var = new ie2();
        }
        this.D = ie2Var;
        this.H = new RectF();
        this.I = true;
        this.m = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        o0();
        n0(getState());
        this.C = new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class c extends Drawable.ConstantState {
        he2 a;
        ch0 b;
        ColorFilter c;
        ColorStateList d;
        ColorStateList e;
        ColorStateList f;
        ColorStateList g;
        PorterDuff.Mode h;
        Rect i;
        float j;
        float k;
        float l;
        int m;
        float n;
        float o;
        float p;
        int q;
        int r;
        int s;
        int t;
        boolean u;
        Paint.Style v;

        public c(he2 he2Var, ch0 ch0Var) {
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.a = he2Var;
            this.b = ch0Var;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            nd1 nd1Var = new nd1(this);
            nd1Var.q = true;
            return nd1Var;
        }

        public c(c cVar) {
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.a = cVar.a;
            this.b = cVar.b;
            this.l = cVar.l;
            this.c = cVar.c;
            this.d = cVar.d;
            this.e = cVar.e;
            this.h = cVar.h;
            this.g = cVar.g;
            this.m = cVar.m;
            this.j = cVar.j;
            this.s = cVar.s;
            this.q = cVar.q;
            this.u = cVar.u;
            this.k = cVar.k;
            this.n = cVar.n;
            this.o = cVar.o;
            this.p = cVar.p;
            this.r = cVar.r;
            this.t = cVar.t;
            this.f = cVar.f;
            this.v = cVar.v;
            if (cVar.i != null) {
                this.i = new Rect(cVar.i);
            }
        }
    }
}
