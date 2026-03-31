package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.google.android.material.badge.BadgeState;
import defpackage.b03;
import defpackage.gb2;
import defpackage.jp2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.q5;
import defpackage.wz2;
import defpackage.xi1;
import defpackage.yi1;
import defpackage.z03;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a extends Drawable implements b03.b {
    private final WeakReference m;
    private final yi1 n;
    private final b03 o;
    private final Rect p;
    private final BadgeState q;
    private float r;
    private float s;
    private int t;
    private float u;
    private float v;
    private float w;
    private WeakReference x;
    private WeakReference y;
    private static final int z = lb2.B;
    private static final int A = m92.b;

    private a(Context context, int i, int i2, int i3, BadgeState.State state) {
        this.m = new WeakReference(context);
        z03.c(context);
        this.p = new Rect();
        b03 b03Var = new b03(this);
        this.o = b03Var;
        b03Var.g().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i, i2, i3, state);
        this.q = badgeState;
        this.n = new yi1(jp2.b(context, B() ? badgeState.m() : badgeState.i(), B() ? badgeState.l() : badgeState.h()).m());
        N();
    }

    private int A() {
        int C = this.q.C();
        if (B()) {
            C = this.q.B();
            Context context = (Context) this.m.get();
            if (context != null) {
                C = q5.c(C, C - this.q.t(), q5.b(0.0f, 1.0f, 0.3f, 1.0f, xi1.f(context) - 1.0f));
            }
        }
        if (this.q.k == 0) {
            C -= Math.round(this.w);
        }
        return C + this.q.c();
    }

    private boolean B() {
        return D() || C();
    }

    private void E() {
        this.o.g().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void F() {
        ColorStateList valueOf = ColorStateList.valueOf(this.q.e());
        if (this.n.D() != valueOf) {
            this.n.i0(valueOf);
            invalidateSelf();
        }
    }

    private void G() {
        this.o.l(true);
        I();
        R();
        invalidateSelf();
    }

    private void H() {
        WeakReference weakReference = this.x;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.x.get();
        WeakReference weakReference2 = this.y;
        Q(view, weakReference2 != null ? (FrameLayout) weakReference2.get() : null);
    }

    private void I() {
        Context context = (Context) this.m.get();
        if (context == null) {
            return;
        }
        this.n.setShapeAppearanceModel(jp2.b(context, B() ? this.q.m() : this.q.i(), B() ? this.q.l() : this.q.h()).m());
        invalidateSelf();
    }

    private void J() {
        wz2 wz2Var;
        Context context = (Context) this.m.get();
        if (context == null || this.o.e() == (wz2Var = new wz2(context, this.q.A()))) {
            return;
        }
        this.o.k(wz2Var, context);
        K();
        R();
        invalidateSelf();
    }

    private void K() {
        this.o.g().setColor(this.q.j());
        invalidateSelf();
    }

    private void L() {
        S();
        this.o.l(true);
        R();
        invalidateSelf();
    }

    private void M() {
        setVisible(this.q.G(), false);
    }

    private void N() {
        I();
        J();
        L();
        G();
        E();
        F();
        K();
        H();
        R();
        M();
    }

    private static void P(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void R() {
        Context context = (Context) this.m.get();
        WeakReference weakReference = this.x;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.p);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference weakReference2 = this.y;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        d(rect2, view);
        b.g(this.p, this.r, this.s, this.v, this.w);
        float f = this.u;
        if (f != -1.0f) {
            this.n.e0(f);
        }
        if (rect.equals(this.p)) {
            return;
        }
        this.n.setBounds(this.p);
    }

    private void S() {
        if (o() != -2) {
            this.t = ((int) Math.pow(10.0d, o() - 1.0d)) - 1;
        } else {
            this.t = p();
        }
    }

    private void b(View view) {
        ViewParent k = k();
        if (k == null) {
            k = view.getParent();
        }
        if ((k instanceof View) && (k.getParent() instanceof View)) {
            c(view, (View) k.getParent());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r0v9 */
    private void c(View view, View view2) {
        float f;
        float f2;
        View view3;
        boolean z2;
        FrameLayout k = k();
        if (k == null) {
            float y = view.getY();
            f2 = view.getX();
            view3 = view.getParent();
            f = y;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            view3 = k;
        }
        while (true) {
            z2 = view3 instanceof View;
            if (!z2 || view3 == view2) {
                break;
            }
            ViewParent parent = view3.getParent();
            if (!(parent instanceof ViewGroup) || ((ViewGroup) parent).getClipChildren()) {
                break;
            }
            View view4 = view3;
            f += view4.getY();
            f2 += view4.getX();
            view3 = view3.getParent();
        }
        if (z2) {
            float y2 = y(f);
            float n = n(f2);
            View view5 = view3;
            float i = i(view5.getHeight(), f);
            float t = t(view5.getWidth(), f2);
            if (y2 < 0.0f) {
                this.s += Math.abs(y2);
            }
            if (n < 0.0f) {
                this.r += Math.abs(n);
            }
            if (i > 0.0f) {
                this.s -= Math.abs(i);
            }
            if (t > 0.0f) {
                this.r -= Math.abs(t);
            }
        }
    }

    private void d(Rect rect, View view) {
        float f = B() ? this.q.d : this.q.c;
        this.u = f;
        if (f != -1.0f) {
            this.v = f;
            this.w = f;
        } else {
            this.v = Math.round((B() ? this.q.g : this.q.e) / 2.0f);
            this.w = Math.round((B() ? this.q.h : this.q.f) / 2.0f);
        }
        if (B()) {
            String h = h();
            this.v = Math.max(this.v, (this.o.h(h) / 2.0f) + this.q.g());
            float max = Math.max(this.w, (this.o.f(h) / 2.0f) + this.q.k());
            this.w = max;
            this.v = Math.max(this.v, max);
        }
        int A2 = A();
        int f2 = this.q.f();
        if (f2 == 8388691 || f2 == 8388693) {
            this.s = rect.bottom - A2;
        } else {
            this.s = rect.top + A2;
        }
        int z2 = z();
        int f3 = this.q.f();
        if (f3 == 8388659 || f3 == 8388691) {
            this.r = this.q.l == 0 ? view.getLayoutDirection() == 0 ? (rect.left + this.v) - ((this.w * 2.0f) - z2) : (rect.right - this.v) + ((this.w * 2.0f) - z2) : view.getLayoutDirection() == 0 ? (rect.left - this.v) + z2 : (rect.right + this.v) - z2;
        } else {
            this.r = this.q.l == 0 ? view.getLayoutDirection() == 0 ? (rect.right + this.v) - z2 : (rect.left - this.v) + z2 : view.getLayoutDirection() == 0 ? (rect.right - this.v) + ((this.w * 2.0f) - z2) : (rect.left + this.v) - ((this.w * 2.0f) - z2);
        }
        if (this.q.F()) {
            b(view);
        } else {
            c(view, null);
        }
    }

    public static a e(Context context) {
        return new a(context, 0, A, z, null);
    }

    static a f(Context context, BadgeState.State state) {
        return new a(context, 0, A, z, state);
    }

    private void g(Canvas canvas) {
        String h = h();
        if (h != null) {
            Rect rect = new Rect();
            this.o.g().getTextBounds(h, 0, h.length(), rect);
            float exactCenterY = this.s - rect.exactCenterY();
            canvas.drawText(h, this.r, rect.bottom <= 0 ? (int) exactCenterY : Math.round(exactCenterY), this.o.g());
        }
    }

    private String h() {
        if (D()) {
            return w();
        }
        if (C()) {
            return r();
        }
        return null;
    }

    private float i(float f, float f2) {
        return ((this.s + this.w) - f) + f2;
    }

    private CharSequence l() {
        return this.q.p();
    }

    private float n(float f) {
        return (this.r - this.v) + f;
    }

    private String r() {
        if (this.t == -2 || q() <= this.t) {
            return NumberFormat.getInstance(this.q.x()).format(q());
        }
        Context context = (Context) this.m.get();
        return context == null ? "" : String.format(this.q.x(), context.getString(gb2.w), Integer.valueOf(this.t), "+");
    }

    private String s() {
        Context context;
        if (this.q.q() == 0 || (context = (Context) this.m.get()) == null) {
            return null;
        }
        return (this.t == -2 || q() <= this.t) ? context.getResources().getQuantityString(this.q.q(), q(), Integer.valueOf(q())) : context.getString(this.q.n(), Integer.valueOf(this.t));
    }

    private float t(float f, float f2) {
        return ((this.r + this.v) - f) + f2;
    }

    private String w() {
        String v = v();
        int o = o();
        if (o == -2 || v == null || v.length() <= o) {
            return v;
        }
        Context context = (Context) this.m.get();
        if (context == null) {
            return "";
        }
        return String.format(context.getString(gb2.k), v.substring(0, o - 1), "…");
    }

    private CharSequence x() {
        CharSequence o = this.q.o();
        return o != null ? o : v();
    }

    private float y(float f) {
        return (this.s - this.w) + f;
    }

    private int z() {
        int r = B() ? this.q.r() : this.q.s();
        if (this.q.k == 1) {
            r += B() ? this.q.j : this.q.i;
        }
        return r + this.q.b();
    }

    public boolean C() {
        return !this.q.E() && this.q.D();
    }

    public boolean D() {
        return this.q.E();
    }

    public void O(int i) {
        BadgeState badgeState = this.q;
        if (badgeState.l != i) {
            badgeState.l = i;
            R();
        }
    }

    public void Q(View view, FrameLayout frameLayout) {
        this.x = new WeakReference(view);
        this.y = new WeakReference(frameLayout);
        P(view);
        R();
        invalidateSelf();
    }

    @Override // b03.b
    public void a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.n.draw(canvas);
        if (B()) {
            g(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.q.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.p.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.p.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public CharSequence j() {
        if (isVisible()) {
            return D() ? x() : C() ? s() : l();
        }
        return null;
    }

    public FrameLayout k() {
        WeakReference weakReference = this.y;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public int m() {
        return this.q.s();
    }

    public int o() {
        return this.q.u();
    }

    @Override // android.graphics.drawable.Drawable, b03.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public int p() {
        return this.q.v();
    }

    public int q() {
        if (this.q.D()) {
            return this.q.w();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.q.I(i);
        E();
    }

    BadgeState.State u() {
        return this.q.y();
    }

    public String v() {
        return this.q.z();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
