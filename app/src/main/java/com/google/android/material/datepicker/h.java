package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import defpackage.ab3;
import defpackage.c1;
import defpackage.e0;
import defpackage.gb2;
import defpackage.j12;
import defpackage.la2;
import defpackage.xa2;
import defpackage.xy1;
import defpackage.y92;
import defpackage.ya2;
import java.util.Calendar;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h<S> extends com.google.android.material.datepicker.m {
    static final Object F0 = "MONTHS_VIEW_GROUP_TAG";
    static final Object G0 = "NAVIGATION_PREV_TAG";
    static final Object H0 = "NAVIGATION_NEXT_TAG";
    static final Object I0 = "SELECTOR_TOGGLE_TAG";
    private View A0;
    private View B0;
    private View C0;
    private MaterialButton D0;
    private AccessibilityManager E0;
    private int q0;
    private DateSelector r0;
    private CalendarConstraints s0;
    private DayViewDecorator t0;
    private Month u0;
    private l v0;
    private com.google.android.material.datepicker.b w0;
    private RecyclerView x0;
    private RecyclerView y0;
    private View z0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnClickListener {
        final /* synthetic */ com.google.android.material.datepicker.l m;

        a(com.google.android.material.datepicker.l lVar) {
            this.m = lVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.H2(this.m.J(h.this.D2().i2() - 1));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements Runnable {
        final /* synthetic */ int m;

        b(int i) {
            this.m = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.y0.u1(this.m);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends e0 {
        c() {
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            super.g(view, c1Var);
            c1Var.w0(null);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends n {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.I = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void S1(RecyclerView.a0 a0Var, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = h.this.y0.getWidth();
                iArr[1] = h.this.y0.getWidth();
            } else {
                iArr[0] = h.this.y0.getHeight();
                iArr[1] = h.this.y0.getHeight();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e implements m {
        e() {
        }

        @Override // com.google.android.material.datepicker.h.m
        public void a(long j) {
            if (h.this.s0.g().T(j)) {
                h.this.r0.h0(j);
                Iterator it = h.this.p0.iterator();
                while (it.hasNext()) {
                    ((xy1) it.next()).b(h.this.r0.d0());
                }
                h.this.y0.getAdapter().n();
                if (h.this.x0 != null) {
                    h.this.x0.getAdapter().n();
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class f extends e0 {
        f() {
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            super.g(view, c1Var);
            c1Var.R0(false);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class g extends RecyclerView.o {
        private final Calendar a = p.r();
        private final Calendar b = p.r();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            if ((recyclerView.getAdapter() instanceof q) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                q qVar = (q) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (j12 j12Var : h.this.r0.w()) {
                    Object obj = j12Var.a;
                    if (obj != null && j12Var.b != null) {
                        this.a.setTimeInMillis(((Long) obj).longValue());
                        this.b.setTimeInMillis(((Long) j12Var.b).longValue());
                        int K = qVar.K(this.a.get(1));
                        int K2 = qVar.K(this.b.get(1));
                        View I = gridLayoutManager.I(K);
                        View I2 = gridLayoutManager.I(K2);
                        int c3 = K / gridLayoutManager.c3();
                        int c32 = K2 / gridLayoutManager.c3();
                        int i = c3;
                        while (i <= c32) {
                            if (gridLayoutManager.I(gridLayoutManager.c3() * i) != null) {
                                canvas.drawRect((i != c3 || I == null) ? 0 : I.getLeft() + (I.getWidth() / 2), r9.getTop() + h.this.w0.d.c(), (i != c32 || I2 == null) ? recyclerView.getWidth() : I2.getLeft() + (I2.getWidth() / 2), r9.getBottom() - h.this.w0.d.b(), h.this.w0.h);
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: com.google.android.material.datepicker.h$h, reason: collision with other inner class name */
    class C0072h extends e0 {
        C0072h() {
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            super.g(view, c1Var);
            c1Var.b(new c1.a(16, h.this.C0.getVisibility() == 0 ? h.this.o0(gb2.X) : h.this.o0(gb2.V)));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class i extends RecyclerView.t {
        final /* synthetic */ com.google.android.material.datepicker.l a;

        i(com.google.android.material.datepicker.l lVar) {
            this.a = lVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i, int i2) {
            int f2 = i < 0 ? h.this.D2().f2() : h.this.D2().i2();
            Month J = this.a.J(f2);
            h.this.u0 = J;
            h.this.D0.setText(this.a.K(f2));
            h.this.L2(this.a.L(J));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.K2();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class k implements View.OnClickListener {
        final /* synthetic */ com.google.android.material.datepicker.l m;

        k(com.google.android.material.datepicker.l lVar) {
            this.m = lVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.H2(this.m.J(h.this.D2().f2() + 1));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    enum l {
        DAY,
        YEAR
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface m {
        void a(long j);
    }

    static int B2(Context context) {
        return context.getResources().getDimensionPixelSize(y92.z0);
    }

    private static int C2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(y92.H0) + resources.getDimensionPixelOffset(y92.I0) + resources.getDimensionPixelOffset(y92.G0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(y92.B0);
        int i2 = com.google.android.material.datepicker.k.s;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(y92.z0) * i2) + ((i2 - 1) * resources.getDimensionPixelOffset(y92.F0)) + resources.getDimensionPixelOffset(y92.x0);
    }

    public static h E2(DateSelector dateSelector, int i2, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        h hVar = new h();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i2);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.k());
        hVar.X1(bundle);
        return hVar;
    }

    private void F2(int i2) {
        this.y0.post(new b(i2));
    }

    private void J2() {
        ab3.j0(this.y0, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L2(int i2) {
        this.A0.setEnabled(i2 + 1 < this.y0.getAdapter().a());
        this.z0.setEnabled(i2 - 1 >= 0);
    }

    private void v2(View view, com.google.android.material.datepicker.l lVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(la2.t);
        this.D0 = materialButton;
        materialButton.setTag(I0);
        ab3.j0(this.D0, new C0072h());
        View findViewById = view.findViewById(la2.v);
        this.z0 = findViewById;
        findViewById.setTag(G0);
        View findViewById2 = view.findViewById(la2.u);
        this.A0 = findViewById2;
        findViewById2.setTag(H0);
        this.B0 = view.findViewById(la2.C);
        this.C0 = view.findViewById(la2.x);
        I2(l.DAY);
        this.D0.setText(this.u0.l());
        this.y0.l(new i(lVar));
        this.D0.setOnClickListener(new j());
        this.A0.setOnClickListener(new k(lVar));
        this.z0.setOnClickListener(new a(lVar));
        L2(lVar.L(this.u0));
    }

    private RecyclerView.o w2() {
        return new g();
    }

    public DateSelector A2() {
        return this.r0;
    }

    LinearLayoutManager D2() {
        return (LinearLayoutManager) this.y0.getLayoutManager();
    }

    void G2() {
        MaterialButton materialButton = this.D0;
        if (materialButton != null) {
            materialButton.sendAccessibilityEvent(8);
        }
    }

    void H2(Month month) {
        com.google.android.material.datepicker.l lVar = (com.google.android.material.datepicker.l) this.y0.getAdapter();
        int L = lVar.L(month);
        AccessibilityManager accessibilityManager = this.E0;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int L2 = L - lVar.L(this.u0);
            boolean z = Math.abs(L2) > 3;
            boolean z2 = L2 > 0;
            this.u0 = month;
            if (z && z2) {
                this.y0.m1(L - 3);
                F2(L);
            } else if (z) {
                this.y0.m1(L + 3);
                F2(L);
            } else {
                F2(L);
            }
        } else {
            this.u0 = month;
            this.y0.m1(L);
        }
        L2(L);
    }

    void I2(l lVar) {
        this.v0 = lVar;
        if (lVar == l.YEAR) {
            this.x0.getLayoutManager().D1(((q) this.x0.getAdapter()).K(this.u0.o));
            this.B0.setVisibility(0);
            this.C0.setVisibility(8);
            this.z0.setVisibility(8);
            this.A0.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.B0.setVisibility(8);
            this.C0.setVisibility(0);
            this.z0.setVisibility(0);
            this.A0.setVisibility(0);
            H2(this.u0);
        }
    }

    void K2() {
        l lVar = this.v0;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            I2(l.DAY);
            this.y0.announceForAccessibility(o0(gb2.Y));
        } else if (lVar == l.DAY) {
            I2(lVar2);
            this.x0.announceForAccessibility(o0(gb2.Z));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        if (bundle == null) {
            bundle = L();
        }
        this.q0 = bundle.getInt("THEME_RES_ID_KEY");
        this.r0 = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.s0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.t0 = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.u0 = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        int i3;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(N(), this.q0);
        this.w0 = new com.google.android.material.datepicker.b(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.E0 = (AccessibilityManager) R1().getSystemService("accessibility");
        Month l2 = this.s0.l();
        if (com.google.android.material.datepicker.i.O2(contextThemeWrapper)) {
            i2 = ya2.z;
            i3 = 1;
        } else {
            i2 = ya2.x;
            i3 = 0;
        }
        View inflate = cloneInContext.inflate(i2, viewGroup, false);
        inflate.setMinimumHeight(C2(R1()));
        GridView gridView = (GridView) inflate.findViewById(la2.y);
        ab3.j0(gridView, new c());
        int i4 = this.s0.i();
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new com.google.android.material.datepicker.g(i4) : new com.google.android.material.datepicker.g()));
        gridView.setNumColumns(l2.p);
        gridView.setEnabled(false);
        this.y0 = (RecyclerView) inflate.findViewById(la2.B);
        this.y0.setLayoutManager(new d(N(), i3, false, i3));
        this.y0.setTag(F0);
        com.google.android.material.datepicker.l lVar = new com.google.android.material.datepicker.l(contextThemeWrapper, this.r0, this.s0, this.t0, new e());
        this.y0.setAdapter(lVar);
        int integer = contextThemeWrapper.getResources().getInteger(xa2.c);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(la2.C);
        this.x0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.x0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.x0.setAdapter(new q(this));
            this.x0.h(w2());
        }
        if (inflate.findViewById(la2.t) != null) {
            v2(inflate, lVar);
        }
        if (!com.google.android.material.datepicker.i.O2(contextThemeWrapper)) {
            new androidx.recyclerview.widget.o().b(this.y0);
        }
        this.y0.m1(lVar.L(this.u0));
        J2();
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void k1(Bundle bundle) {
        super.k1(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.q0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.r0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.s0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.t0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.u0);
    }

    @Override // com.google.android.material.datepicker.m
    public boolean k2(xy1 xy1Var) {
        return super.k2(xy1Var);
    }

    CalendarConstraints x2() {
        return this.s0;
    }

    com.google.android.material.datepicker.b y2() {
        return this.w0;
    }

    Month z2() {
        return this.u0;
    }
}
