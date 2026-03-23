package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import defpackage.b0;
import defpackage.b12;
import defpackage.ix2;
import defpackage.j1;
import defpackage.jt1;
import defpackage.n12;
import defpackage.o02;
import defpackage.o12;
import defpackage.w12;
import defpackage.wq1;
import java.util.Calendar;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class h<S> extends com.google.android.material.datepicker.m {
    static final Object D0 = "MONTHS_VIEW_GROUP_TAG";
    static final Object E0 = "NAVIGATION_PREV_TAG";
    static final Object F0 = "NAVIGATION_NEXT_TAG";
    static final Object G0 = "SELECTOR_TOGGLE_TAG";
    private View A0;
    private View B0;
    private View C0;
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements View.OnClickListener {
        final /* synthetic */ com.google.android.material.datepicker.l m;

        a(com.google.android.material.datepicker.l lVar) {
            this.m = lVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i2 = h.this.B2().i2() - 1;
            if (i2 >= 0) {
                h.this.E2(this.m.J(i2));
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends b0 {
        c() {
        }

        @Override // defpackage.b0
        public void g(View view, j1 j1Var) {
            super.g(view, j1Var);
            j1Var.q0(null);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements m {
        e() {
        }

        @Override // com.google.android.material.datepicker.h.m
        public void a(long j) {
            if (h.this.s0.h().M(j)) {
                h.this.r0.b0(j);
                Iterator it = h.this.p0.iterator();
                while (it.hasNext()) {
                    ((wq1) it.next()).b(h.this.r0.X());
                }
                h.this.y0.getAdapter().n();
                if (h.this.x0 != null) {
                    h.this.x0.getAdapter().n();
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f extends b0 {
        f() {
        }

        @Override // defpackage.b0
        public void g(View view, j1 j1Var) {
            super.g(view, j1Var);
            j1Var.L0(false);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
                for (jt1 jt1Var : h.this.r0.r()) {
                    Object obj = jt1Var.a;
                    if (obj != null && jt1Var.b != null) {
                        this.a.setTimeInMillis(((Long) obj).longValue());
                        this.b.setTimeInMillis(((Long) jt1Var.b).longValue());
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: com.google.android.material.datepicker.h$h, reason: collision with other inner class name */
    class C0078h extends b0 {
        C0078h() {
        }

        @Override // defpackage.b0
        public void g(View view, j1 j1Var) {
            super.g(view, j1Var);
            j1Var.z0(h.this.C0.getVisibility() == 0 ? h.this.o0(w12.W) : h.this.o0(w12.U));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class i extends RecyclerView.t {
        final /* synthetic */ com.google.android.material.datepicker.l a;
        final /* synthetic */ MaterialButton b;

        i(com.google.android.material.datepicker.l lVar, MaterialButton materialButton) {
            this.a = lVar;
            this.b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i) {
            if (i == 0) {
                recyclerView.announceForAccessibility(this.b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i, int i2) {
            int f2 = i < 0 ? h.this.B2().f2() : h.this.B2().i2();
            h.this.u0 = this.a.J(f2);
            this.b.setText(this.a.K(f2));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.H2();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class k implements View.OnClickListener {
        final /* synthetic */ com.google.android.material.datepicker.l m;

        k(com.google.android.material.datepicker.l lVar) {
            this.m = lVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int f2 = h.this.B2().f2() + 1;
            if (f2 < h.this.y0.getAdapter().a()) {
                h.this.E2(this.m.J(f2));
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    enum l {
        DAY,
        YEAR
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface m {
        void a(long j);
    }

    private static int A2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(o02.z0) + resources.getDimensionPixelOffset(o02.A0) + resources.getDimensionPixelOffset(o02.y0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(o02.t0);
        int i2 = com.google.android.material.datepicker.k.s;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(o02.r0) * i2) + ((i2 - 1) * resources.getDimensionPixelOffset(o02.x0)) + resources.getDimensionPixelOffset(o02.p0);
    }

    public static h C2(DateSelector dateSelector, int i2, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        h hVar = new h();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i2);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.l());
        hVar.X1(bundle);
        return hVar;
    }

    private void D2(int i2) {
        this.y0.post(new b(i2));
    }

    private void G2() {
        ix2.q0(this.y0, new f());
    }

    private void t2(View view, com.google.android.material.datepicker.l lVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(b12.t);
        materialButton.setTag(G0);
        ix2.q0(materialButton, new C0078h());
        View findViewById = view.findViewById(b12.v);
        this.z0 = findViewById;
        findViewById.setTag(E0);
        View findViewById2 = view.findViewById(b12.u);
        this.A0 = findViewById2;
        findViewById2.setTag(F0);
        this.B0 = view.findViewById(b12.D);
        this.C0 = view.findViewById(b12.y);
        F2(l.DAY);
        materialButton.setText(this.u0.i());
        this.y0.l(new i(lVar, materialButton));
        materialButton.setOnClickListener(new j());
        this.A0.setOnClickListener(new k(lVar));
        this.z0.setOnClickListener(new a(lVar));
    }

    private RecyclerView.o u2() {
        return new g();
    }

    static int z2(Context context) {
        return context.getResources().getDimensionPixelSize(o02.r0);
    }

    LinearLayoutManager B2() {
        return (LinearLayoutManager) this.y0.getLayoutManager();
    }

    void E2(Month month) {
        com.google.android.material.datepicker.l lVar = (com.google.android.material.datepicker.l) this.y0.getAdapter();
        int L = lVar.L(month);
        int L2 = L - lVar.L(this.u0);
        boolean z = Math.abs(L2) > 3;
        boolean z2 = L2 > 0;
        this.u0 = month;
        if (z && z2) {
            this.y0.m1(L - 3);
            D2(L);
        } else if (!z) {
            D2(L);
        } else {
            this.y0.m1(L + 3);
            D2(L);
        }
    }

    void F2(l lVar) {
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
            E2(this.u0);
        }
    }

    void H2() {
        l lVar = this.v0;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            F2(l.DAY);
        } else if (lVar == l.DAY) {
            F2(lVar2);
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
        Month m2 = this.s0.m();
        if (com.google.android.material.datepicker.i.R2(contextThemeWrapper)) {
            i2 = o12.x;
            i3 = 1;
        } else {
            i2 = o12.v;
            i3 = 0;
        }
        View inflate = cloneInContext.inflate(i2, viewGroup, false);
        inflate.setMinimumHeight(A2(R1()));
        GridView gridView = (GridView) inflate.findViewById(b12.z);
        ix2.q0(gridView, new c());
        int j2 = this.s0.j();
        gridView.setAdapter((ListAdapter) (j2 > 0 ? new com.google.android.material.datepicker.g(j2) : new com.google.android.material.datepicker.g()));
        gridView.setNumColumns(m2.p);
        gridView.setEnabled(false);
        this.y0 = (RecyclerView) inflate.findViewById(b12.C);
        this.y0.setLayoutManager(new d(N(), i3, false, i3));
        this.y0.setTag(D0);
        com.google.android.material.datepicker.l lVar = new com.google.android.material.datepicker.l(contextThemeWrapper, this.r0, this.s0, this.t0, new e());
        this.y0.setAdapter(lVar);
        int integer = contextThemeWrapper.getResources().getInteger(n12.c);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(b12.D);
        this.x0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.x0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.x0.setAdapter(new q(this));
            this.x0.h(u2());
        }
        if (inflate.findViewById(b12.t) != null) {
            t2(inflate, lVar);
        }
        if (!com.google.android.material.datepicker.i.R2(contextThemeWrapper)) {
            new androidx.recyclerview.widget.o().b(this.y0);
        }
        this.y0.m1(lVar.L(this.u0));
        G2();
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
    public boolean k2(wq1 wq1Var) {
        return super.k2(wq1Var);
    }

    CalendarConstraints v2() {
        return this.s0;
    }

    com.google.android.material.datepicker.b w2() {
        return this.w0;
    }

    Month x2() {
        return this.u0;
    }

    public DateSelector y2() {
        return this.r0;
    }
}
