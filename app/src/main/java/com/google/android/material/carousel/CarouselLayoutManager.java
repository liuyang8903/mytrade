package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.carousel.f;
import defpackage.j22;
import defpackage.o02;
import defpackage.ow1;
import defpackage.p5;
import defpackage.sd1;
import defpackage.z10;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class CarouselLayoutManager extends RecyclerView.p implements com.google.android.material.carousel.b, RecyclerView.z.b {
    private int A;
    private Map B;
    private com.google.android.material.carousel.c C;
    private final View.OnLayoutChangeListener D;
    private int E;
    private int F;
    private int G;
    int s;
    int t;
    int u;
    private boolean v;
    private final c w;
    private com.google.android.material.carousel.d x;
    private g y;
    private f z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends l {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.z
        public PointF a(int i) {
            return CarouselLayoutManager.this.d(i);
        }

        @Override // androidx.recyclerview.widget.l
        public int t(View view, int i) {
            if (CarouselLayoutManager.this.y == null || !CarouselLayoutManager.this.g()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.i2(carouselLayoutManager.m0(view));
        }

        @Override // androidx.recyclerview.widget.l
        public int u(View view, int i) {
            if (CarouselLayoutManager.this.y == null || CarouselLayoutManager.this.g()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.i2(carouselLayoutManager.m0(view));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b {
        final View a;
        final float b;
        final float c;
        final d d;

        b(View view, float f, float f2, d dVar) {
            this.a = view;
            this.b = f;
            this.c = f2;
            this.d = dVar;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c extends RecyclerView.o {
        private final Paint a;
        private List b;

        c() {
            Paint paint = new Paint();
            this.a = paint;
            this.b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void k(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            super.k(canvas, recyclerView, a0Var);
            this.a.setStrokeWidth(recyclerView.getResources().getDimension(o02.C));
            for (f.c cVar : this.b) {
                this.a.setColor(z10.c(-65281, -16776961, cVar.c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).g()) {
                    canvas.drawLine(cVar.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).C2(), cVar.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).x2(), this.a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).z2(), cVar.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).A2(), cVar.b, this.a);
                }
            }
        }

        void l(List list) {
            this.b = Collections.unmodifiableList(list);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d {
        final f.c a;
        final f.c b;

        d(f.c cVar, f.c cVar2) {
            ow1.a(cVar.a <= cVar2.a);
            this.a = cVar;
            this.b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int A2() {
        return this.C.j();
    }

    private int B2() {
        return this.C.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C2() {
        return this.C.l();
    }

    private int D2() {
        if (S() || !this.x.f()) {
            return 0;
        }
        return w2() == 1 ? i0() : k0();
    }

    private int E2(int i, f fVar) {
        return H2() ? (int) (((p2() - fVar.h().a) - (i * fVar.f())) - (fVar.f() / 2.0f)) : (int) (((i * fVar.f()) - fVar.a().a) + (fVar.f() / 2.0f));
    }

    private int F2(int i, f fVar) {
        int i2 = Integer.MAX_VALUE;
        for (f.c cVar : fVar.e()) {
            float f = (i * fVar.f()) + (fVar.f() / 2.0f);
            int p2 = (H2() ? (int) ((p2() - cVar.a) - f) : (int) (f - cVar.a)) - this.s;
            if (Math.abs(i2) > Math.abs(p2)) {
                i2 = p2;
            }
        }
        return i2;
    }

    private static d G2(List list, float f, boolean z) {
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        float f4 = Float.MAX_VALUE;
        float f5 = -3.4028235E38f;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < list.size(); i5++) {
            f.c cVar = (f.c) list.get(i5);
            float f6 = z ? cVar.b : cVar.a;
            float abs = Math.abs(f6 - f);
            if (f6 <= f && abs <= f2) {
                i = i5;
                f2 = abs;
            }
            if (f6 > f && abs <= f3) {
                i3 = i5;
                f3 = abs;
            }
            if (f6 <= f4) {
                i2 = i5;
                f4 = f6;
            }
            if (f6 > f5) {
                i4 = i5;
                f5 = f6;
            }
        }
        if (i == -1) {
            i = i2;
        }
        if (i3 == -1) {
            i3 = i4;
        }
        return new d((f.c) list.get(i), (f.c) list.get(i3));
    }

    private boolean I2(float f, d dVar) {
        float b2 = b2(f, u2(f, dVar) / 2.0f);
        return H2() ? b2 < 0.0f : b2 > ((float) p2());
    }

    private boolean J2(float f, d dVar) {
        float a2 = a2(f, u2(f, dVar) / 2.0f);
        return H2() ? a2 > ((float) p2()) : a2 < 0.0f;
    }

    private void K2() {
        if (this.v && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i = 0; i < P(); i++) {
                View O = O(i);
                Log.d("CarouselLayoutManager", "item position " + m0(O) + ", center:" + q2(O) + ", child index:" + i);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    private b L2(RecyclerView.v vVar, float f, int i) {
        View o = vVar.o(i);
        G0(o, 0, 0);
        float a2 = a2(f, this.z.f() / 2.0f);
        d G2 = G2(this.z.g(), a2, false);
        return new b(o, a2, f2(o, a2, G2), G2);
    }

    private float M2(View view, float f, float f2, Rect rect) {
        float a2 = a2(f, f2);
        d G2 = G2(this.z.g(), a2, false);
        float f22 = f2(view, a2, G2);
        super.V(view, rect);
        W2(view, a2, G2);
        this.C.o(view, rect, f2, f22);
        return f22;
    }

    private void N2(RecyclerView.v vVar) {
        View o = vVar.o(0);
        G0(o, 0, 0);
        f g = this.x.g(this, o);
        if (H2()) {
            g = f.n(g, p2());
        }
        this.y = g.f(this, g, r2(), t2(), D2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O2() {
        this.y = null;
        z1();
    }

    private void P2(RecyclerView.v vVar) {
        while (P() > 0) {
            View O = O(0);
            float q2 = q2(O);
            if (!J2(q2, G2(this.z.g(), q2, true))) {
                break;
            } else {
                s1(O, vVar);
            }
        }
        while (P() - 1 >= 0) {
            View O2 = O(P() - 1);
            float q22 = q2(O2);
            if (!I2(q22, G2(this.z.g(), q22, true))) {
                return;
            } else {
                s1(O2, vVar);
            }
        }
    }

    private int Q2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (P() == 0 || i == 0) {
            return 0;
        }
        if (this.y == null) {
            N2(vVar);
        }
        int j2 = j2(i, this.s, this.t, this.u);
        this.s += j2;
        X2(this.y);
        float f = this.z.f() / 2.0f;
        float g2 = g2(m0(O(0)));
        Rect rect = new Rect();
        float f2 = H2() ? this.z.h().b : this.z.a().b;
        float f3 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < P(); i2++) {
            View O = O(i2);
            float abs = Math.abs(f2 - M2(O, g2, f, rect));
            if (O != null && abs < f3) {
                this.F = m0(O);
                f3 = abs;
            }
            g2 = a2(g2, this.z.f());
        }
        m2(vVar, a0Var);
        return j2;
    }

    private void R2(RecyclerView recyclerView, int i) {
        if (g()) {
            recyclerView.scrollBy(i, 0);
        } else {
            recyclerView.scrollBy(0, i);
        }
    }

    public static /* synthetic */ void T1(final CarouselLayoutManager carouselLayoutManager, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        carouselLayoutManager.getClass();
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        view.post(new Runnable() { // from class: fj
            @Override // java.lang.Runnable
            public final void run() {
                CarouselLayoutManager.this.O2();
            }
        });
    }

    private void T2(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j22.p1);
            S2(obtainStyledAttributes.getInt(j22.q1, 0));
            V2(obtainStyledAttributes.getInt(j22.s8, 0));
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void W2(View view, float f, d dVar) {
        if (view instanceof h) {
            f.c cVar = dVar.a;
            float f2 = cVar.c;
            f.c cVar2 = dVar.b;
            float b2 = p5.b(f2, cVar2.c, cVar.a, cVar2.a, f);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF f3 = this.C.f(height, width, p5.b(0.0f, height / 2.0f, 0.0f, 1.0f, b2), p5.b(0.0f, width / 2.0f, 0.0f, 1.0f, b2));
            float f22 = f2(view, f, dVar);
            RectF rectF = new RectF(f22 - (f3.width() / 2.0f), f22 - (f3.height() / 2.0f), f22 + (f3.width() / 2.0f), (f3.height() / 2.0f) + f22);
            RectF rectF2 = new RectF(z2(), C2(), A2(), x2());
            if (this.x.f()) {
                this.C.a(f3, rectF, rectF2);
            }
            this.C.n(f3, rectF, rectF2);
            ((h) view).setMaskRectF(f3);
        }
    }

    private void X2(g gVar) {
        int i = this.u;
        int i2 = this.t;
        if (i <= i2) {
            this.z = H2() ? gVar.h() : gVar.l();
        } else {
            this.z = gVar.j(this.s, i2, i);
        }
        this.w.l(this.z.g());
    }

    private void Y2() {
        int a2 = a();
        int i = this.E;
        if (a2 == i || this.y == null) {
            return;
        }
        if (this.x.h(this, i)) {
            O2();
        }
        this.E = a2;
    }

    private void Z1(View view, int i, b bVar) {
        float f = this.z.f() / 2.0f;
        k(view, i);
        float f2 = bVar.c;
        this.C.m(view, (int) (f2 - f), (int) (f2 + f));
        W2(view, bVar.b, bVar.d);
    }

    private void Z2() {
        if (!this.v || P() < 1) {
            return;
        }
        int i = 0;
        while (i < P() - 1) {
            int m0 = m0(O(i));
            int i2 = i + 1;
            int m02 = m0(O(i2));
            if (m0 > m02) {
                K2();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i + "] had adapter position [" + m0 + "] and child at index [" + i2 + "] had adapter position [" + m02 + "].");
            }
            i = i2;
        }
    }

    private float a2(float f, float f2) {
        return H2() ? f - f2 : f + f2;
    }

    private float b2(float f, float f2) {
        return H2() ? f + f2 : f - f2;
    }

    private void c2(RecyclerView.v vVar, int i, int i2) {
        if (i < 0 || i >= a()) {
            return;
        }
        b L2 = L2(vVar, g2(i), i);
        Z1(L2.a, i2, L2);
    }

    private void d2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i) {
        float g2 = g2(i);
        while (i < a0Var.b()) {
            b L2 = L2(vVar, g2, i);
            if (I2(L2.c, L2.d)) {
                return;
            }
            g2 = a2(g2, this.z.f());
            if (!J2(L2.c, L2.d)) {
                Z1(L2.a, -1, L2);
            }
            i++;
        }
    }

    private void e2(RecyclerView.v vVar, int i) {
        float g2 = g2(i);
        while (i >= 0) {
            b L2 = L2(vVar, g2, i);
            if (J2(L2.c, L2.d)) {
                return;
            }
            g2 = b2(g2, this.z.f());
            if (!I2(L2.c, L2.d)) {
                Z1(L2.a, 0, L2);
            }
            i--;
        }
    }

    private float f2(View view, float f, d dVar) {
        f.c cVar = dVar.a;
        float f2 = cVar.b;
        f.c cVar2 = dVar.b;
        float b2 = p5.b(f2, cVar2.b, cVar.a, cVar2.a, f);
        if (dVar.b != this.z.c() && dVar.a != this.z.j()) {
            return b2;
        }
        float e = this.C.e((RecyclerView.LayoutParams) view.getLayoutParams()) / this.z.f();
        f.c cVar3 = dVar.b;
        return b2 + ((f - cVar3.a) * ((1.0f - cVar3.c) + e));
    }

    private float g2(int i) {
        return a2(B2() - this.s, this.z.f() * i);
    }

    private int h2(RecyclerView.a0 a0Var, g gVar) {
        boolean H2 = H2();
        f l = H2 ? gVar.l() : gVar.h();
        f.c a2 = H2 ? l.a() : l.h();
        int b2 = (int) (((((a0Var.b() - 1) * l.f()) * (H2 ? -1.0f : 1.0f)) - (a2.a - B2())) + (y2() - a2.a) + (H2 ? -a2.g : a2.h));
        return H2 ? Math.min(0, b2) : Math.max(0, b2);
    }

    private static int j2(int i, int i2, int i3, int i4) {
        int i5 = i2 + i;
        return i5 < i3 ? i3 - i2 : i5 > i4 ? i4 - i2 : i;
    }

    private int k2(g gVar) {
        boolean H2 = H2();
        f h = H2 ? gVar.h() : gVar.l();
        return (int) (B2() - b2((H2 ? h.h() : h.a()).a, h.f() / 2.0f));
    }

    private int l2(int i) {
        int w2 = w2();
        if (i == 1) {
            return -1;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 17) {
            if (w2 == 0) {
                return H2() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i == 33) {
            return w2 == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            if (w2 == 0) {
                return H2() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i == 130) {
            return w2 == 1 ? 1 : Integer.MIN_VALUE;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i);
        return Integer.MIN_VALUE;
    }

    private void m2(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        P2(vVar);
        if (P() == 0) {
            e2(vVar, this.A - 1);
            d2(vVar, a0Var, this.A);
        } else {
            int m0 = m0(O(0));
            int m02 = m0(O(P() - 1));
            e2(vVar, m0 - 1);
            d2(vVar, a0Var, m02 + 1);
        }
        Z2();
    }

    private View n2() {
        return O(H2() ? 0 : P() - 1);
    }

    private View o2() {
        return O(H2() ? P() - 1 : 0);
    }

    private int p2() {
        return g() ? b() : c();
    }

    private float q2(View view) {
        super.V(view, new Rect());
        return g() ? r0.centerX() : r0.centerY();
    }

    private int r2() {
        int i;
        int i2;
        if (P() <= 0) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) O(0).getLayoutParams();
        if (this.C.a == 0) {
            i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return i + i2;
    }

    private f s2(int i) {
        f fVar;
        Map map = this.B;
        return (map == null || (fVar = (f) map.get(Integer.valueOf(sd1.b(i, 0, Math.max(0, a() + (-1)))))) == null) ? this.y.g() : fVar;
    }

    private int t2() {
        if (S() || !this.x.f()) {
            return 0;
        }
        return w2() == 1 ? l0() : j0();
    }

    private float u2(float f, d dVar) {
        f.c cVar = dVar.a;
        float f2 = cVar.d;
        f.c cVar2 = dVar.b;
        return p5.b(f2, cVar2.d, cVar.b, cVar2.b, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int x2() {
        return this.C.g();
    }

    private int y2() {
        return this.C.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int z2() {
        return this.C.i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.a0 a0Var) {
        return this.s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int B(RecyclerView.a0 a0Var) {
        return this.u - this.t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (q()) {
            return Q2(i, vVar, a0Var);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void D1(int i) {
        this.F = i;
        if (this.y == null) {
            return;
        }
        this.s = E2(i, s2(i));
        this.A = sd1.b(i, 0, Math.max(0, a() - 1));
        X2(this.y);
        z1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int E1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (r()) {
            return Q2(i, vVar, a0Var);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G0(View view, int i, int i2) {
        if (!(view instanceof h)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        Rect rect = new Rect();
        p(view, rect);
        int i3 = i + rect.left + rect.right;
        int i4 = i2 + rect.top + rect.bottom;
        g gVar = this.y;
        float f = (gVar == null || this.C.a != 0) ? ((ViewGroup.MarginLayoutParams) layoutParams).width : gVar.g().f();
        g gVar2 = this.y;
        view.measure(RecyclerView.p.Q(t0(), u0(), j0() + k0() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i3, (int) f, q()), RecyclerView.p.Q(c0(), d0(), l0() + i0() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i4, (int) ((gVar2 == null || this.C.a != 1) ? ((ViewGroup.MarginLayoutParams) layoutParams).height : gVar2.g().f()), r()));
    }

    boolean H2() {
        return g() && e0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.LayoutParams J() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView recyclerView) {
        super.M0(recyclerView);
        this.x.e(recyclerView.getContext());
        O2();
        recyclerView.addOnLayoutChangeListener(this.D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.O0(recyclerView, vVar);
        recyclerView.removeOnLayoutChangeListener(this.D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        a aVar = new a(recyclerView.getContext());
        aVar.p(i);
        P1(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View P0(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int l2;
        if (P() == 0 || (l2 = l2(i)) == Integer.MIN_VALUE) {
            return null;
        }
        if (l2 == -1) {
            if (m0(view) == 0) {
                return null;
            }
            c2(vVar, m0(O(0)) - 1, 0);
            return o2();
        }
        if (m0(view) == a() - 1) {
            return null;
        }
        c2(vVar, m0(O(P() - 1)) + 1, -1);
        return n2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Q0(AccessibilityEvent accessibilityEvent) {
        super.Q0(accessibilityEvent);
        if (P() > 0) {
            accessibilityEvent.setFromIndex(m0(O(0)));
            accessibilityEvent.setToIndex(m0(O(P() - 1)));
        }
    }

    public void S2(int i) {
        this.G = i;
        O2();
    }

    public void U2(com.google.android.material.carousel.d dVar) {
        this.x = dVar;
        O2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void V(View view, Rect rect) {
        super.V(view, rect);
        float centerY = rect.centerY();
        if (g()) {
            centerY = rect.centerX();
        }
        float u2 = u2(centerY, G2(this.z.g(), centerY, true));
        float width = g() ? (rect.width() - u2) / 2.0f : 0.0f;
        float height = g() ? 0.0f : (rect.height() - u2) / 2.0f;
        rect.set((int) (rect.left + width), (int) (rect.top + height), (int) (rect.right - width), (int) (rect.bottom - height));
    }

    public void V2(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        m(null);
        com.google.android.material.carousel.c cVar = this.C;
        if (cVar == null || i != cVar.a) {
            this.C = com.google.android.material.carousel.c.c(this, i);
            O2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView recyclerView, int i, int i2) {
        super.X0(recyclerView, i, i2);
        Y2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a1(RecyclerView recyclerView, int i, int i2) {
        super.a1(recyclerView, i, i2);
        Y2();
    }

    @Override // com.google.android.material.carousel.b
    public int b() {
        return t0();
    }

    @Override // com.google.android.material.carousel.b
    public int c() {
        return c0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF d(int i) {
        if (this.y == null) {
            return null;
        }
        int v2 = v2(i, s2(i));
        return g() ? new PointF(v2, 0.0f) : new PointF(0.0f, v2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void d1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (a0Var.b() <= 0 || p2() <= 0.0f) {
            q1(vVar);
            this.A = 0;
            return;
        }
        boolean H2 = H2();
        boolean z = this.y == null;
        if (z) {
            N2(vVar);
        }
        int k2 = k2(this.y);
        int h2 = h2(a0Var, this.y);
        this.t = H2 ? h2 : k2;
        if (H2) {
            h2 = k2;
        }
        this.u = h2;
        if (z) {
            this.s = k2;
            this.B = this.y.i(a(), this.t, this.u, H2());
            int i = this.F;
            if (i != -1) {
                this.s = E2(i, s2(i));
            }
        }
        int i2 = this.s;
        this.s = i2 + j2(0, i2, this.t, this.u);
        this.A = sd1.b(this.A, 0, a0Var.b());
        X2(this.y);
        C(vVar);
        m2(vVar, a0Var);
        this.E = a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void e1(RecyclerView.a0 a0Var) {
        super.e1(a0Var);
        if (P() == 0) {
            this.A = 0;
        } else {
            this.A = m0(O(0));
        }
        Z2();
    }

    @Override // com.google.android.material.carousel.b
    public int f() {
        return this.G;
    }

    @Override // com.google.android.material.carousel.b
    public boolean g() {
        return this.C.a == 0;
    }

    int i2(int i) {
        return (int) (this.s - E2(i, s2(i)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean q() {
        return g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean r() {
        return !g();
    }

    int v2(int i, f fVar) {
        return E2(i, fVar) - this.s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.a0 a0Var) {
        if (P() == 0 || this.y == null || a() <= 1) {
            return 0;
        }
        return (int) (t0() * (this.y.g().f() / y(a0Var)));
    }

    public int w2() {
        return this.C.a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.a0 a0Var) {
        return this.s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean x0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y(RecyclerView.a0 a0Var) {
        return this.u - this.t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean y1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int F2;
        if (this.y == null || (F2 = F2(m0(view), s2(m0(view)))) == 0) {
            return false;
        }
        R2(recyclerView, F2(m0(view), this.y.j(this.s + j2(F2, this.s, this.t, this.u), this.t, this.u)));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.a0 a0Var) {
        if (P() == 0 || this.y == null || a() <= 1) {
            return 0;
        }
        return (int) (c0() * (this.y.g().f() / B(a0Var)));
    }

    public CarouselLayoutManager(com.google.android.material.carousel.d dVar) {
        this(dVar, 0);
    }

    public CarouselLayoutManager(com.google.android.material.carousel.d dVar, int i) {
        this.v = false;
        this.w = new c();
        this.A = 0;
        this.D = new View.OnLayoutChangeListener() { // from class: ej
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                CarouselLayoutManager.T1(CarouselLayoutManager.this, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        };
        this.F = -1;
        this.G = 0;
        U2(dVar);
        V2(i);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.v = false;
        this.w = new c();
        this.A = 0;
        this.D = new View.OnLayoutChangeListener() { // from class: ej
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i22, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                CarouselLayoutManager.T1(CarouselLayoutManager.this, view, i22, i3, i4, i5, i6, i7, i8, i9);
            }
        };
        this.F = -1;
        this.G = 0;
        U2(new i());
        T2(context, attributeSet);
    }
}
