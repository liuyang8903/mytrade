package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.aq1;
import defpackage.az2;
import defpackage.b0;
import defpackage.b12;
import defpackage.b22;
import defpackage.c02;
import defpackage.f03;
import defpackage.gd1;
import defpackage.ix2;
import defpackage.j1;
import defpackage.nd1;
import defpackage.o12;
import defpackage.wc1;
import defpackage.xg0;
import defpackage.y6;
import defpackage.z03;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class a extends y6 {
    private boolean A;
    private wc1 B;
    private BottomSheetBehavior.g C;
    private BottomSheetBehavior r;
    private FrameLayout s;
    private CoordinatorLayout t;
    private FrameLayout u;
    boolean v;
    boolean w;
    private boolean x;
    private boolean y;
    private f z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: com.google.android.material.bottomsheet.a$a, reason: collision with other inner class name */
    class C0073a implements aq1 {
        C0073a() {
        }

        @Override // defpackage.aq1
        public z03 a(View view, z03 z03Var) {
            if (a.this.z != null) {
                a.this.r.F0(a.this.z);
            }
            if (z03Var != null) {
                a aVar = a.this;
                aVar.z = new f(aVar.u, z03Var, null);
                a.this.z.e(a.this.getWindow());
                a.this.r.c0(a.this.z);
            }
            return z03Var;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            if (aVar.w && aVar.isShowing() && a.this.v()) {
                a.this.cancel();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends b0 {
        c() {
        }

        @Override // defpackage.b0
        public void g(View view, j1 j1Var) {
            super.g(view, j1Var);
            if (!a.this.w) {
                j1Var.t0(false);
            } else {
                j1Var.a(1048576);
                j1Var.t0(true);
            }
        }

        @Override // defpackage.b0
        public boolean j(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                a aVar = a.this;
                if (aVar.w) {
                    aVar.cancel();
                    return true;
                }
            }
            return super.j(view, i, bundle);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class f extends BottomSheetBehavior.g {
        private final Boolean a;
        private final z03 b;
        private Window c;
        private boolean d;

        /* synthetic */ f(View view, z03 z03Var, C0073a c0073a) {
            this(view, z03Var);
        }

        private void d(View view) {
            if (view.getTop() < this.b.l()) {
                Window window = this.c;
                if (window != null) {
                    Boolean bool = this.a;
                    xg0.f(window, bool == null ? this.d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.b.l() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.c;
                if (window2 != null) {
                    xg0.f(window2, this.d);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        void a(View view) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, float f) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(View view, int i) {
            d(view);
        }

        void e(Window window) {
            if (this.c == window) {
                return;
            }
            this.c = window;
            if (window != null) {
                this.d = f03.a(window, window.getDecorView()).b();
            }
        }

        private f(View view, z03 z03Var) {
            this.b = z03Var;
            nd1 t0 = BottomSheetBehavior.q0(view).t0();
            ColorStateList x = t0 != null ? t0.x() : ix2.t(view);
            if (x != null) {
                this.a = Boolean.valueOf(gd1.i(x.getDefaultColor()));
                return;
            }
            Integer h = az2.h(view);
            if (h != null) {
                this.a = Boolean.valueOf(gd1.i(h.intValue()));
            } else {
                this.a = null;
            }
        }
    }

    public a(Context context, int i) {
        super(context, j(context, i));
        this.w = true;
        this.x = true;
        this.C = new e();
        l(1);
        this.A = getContext().getTheme().obtainStyledAttributes(new int[]{c02.C}).getBoolean(0, false);
    }

    private static int j(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(c02.g, typedValue, true) ? typedValue.resourceId : b22.h;
    }

    private FrameLayout q() {
        if (this.s == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), o12.b, null);
            this.s = frameLayout;
            this.t = (CoordinatorLayout) frameLayout.findViewById(b12.e);
            FrameLayout frameLayout2 = (FrameLayout) this.s.findViewById(b12.f);
            this.u = frameLayout2;
            BottomSheetBehavior q0 = BottomSheetBehavior.q0(frameLayout2);
            this.r = q0;
            q0.c0(this.C);
            this.r.Q0(this.w);
            this.B = new wc1(this.r, this.u);
        }
        return this.s;
    }

    private void w() {
        wc1 wc1Var = this.B;
        if (wc1Var == null) {
            return;
        }
        if (this.w) {
            wc1Var.c();
        } else {
            wc1Var.f();
        }
    }

    private View x(int i, View view, ViewGroup.LayoutParams layoutParams) {
        q();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.s.findViewById(b12.e);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.A) {
            ix2.E0(this.u, new C0073a());
        }
        this.u.removeAllViews();
        if (layoutParams == null) {
            this.u.addView(view);
        } else {
            this.u.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(b12.t0).setOnClickListener(new b());
        ix2.q0(this.u, new c());
        this.u.setOnTouchListener(new d());
        return this.s;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior r = r();
        if (!this.v || r.u0() == 5) {
            super.cancel();
        } else {
            r.Y0(5);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.A && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.t;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            f03.b(window, !z);
            f fVar = this.z;
            if (fVar != null) {
                fVar.e(window);
            }
        }
        w();
    }

    @Override // defpackage.y6, defpackage.w30, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            int i = Build.VERSION.SDK_INT;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (i < 23) {
                window.addFlags(67108864);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        f fVar = this.z;
        if (fVar != null) {
            fVar.e(null);
        }
        wc1 wc1Var = this.B;
        if (wc1Var != null) {
            wc1Var.f();
        }
    }

    @Override // defpackage.w30, android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.r;
        if (bottomSheetBehavior == null || bottomSheetBehavior.u0() != 5) {
            return;
        }
        this.r.Y0(4);
    }

    public BottomSheetBehavior r() {
        if (this.r == null) {
            q();
        }
        return this.r;
    }

    public boolean s() {
        return this.v;
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.w != z) {
            this.w = z;
            BottomSheetBehavior bottomSheetBehavior = this.r;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.Q0(z);
            }
            if (getWindow() != null) {
                w();
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.w) {
            this.w = true;
        }
        this.x = z;
        this.y = true;
    }

    @Override // defpackage.y6, defpackage.w30, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(x(i, null, null));
    }

    void t() {
        this.r.F0(this.C);
    }

    boolean v() {
        if (!this.y) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.x = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            this.y = true;
        }
        return this.x;
    }

    @Override // defpackage.y6, defpackage.w30, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(x(0, view, null));
    }

    @Override // defpackage.y6, defpackage.w30, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(x(0, view, layoutParams));
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e extends BottomSheetBehavior.g {
        e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(View view, int i) {
            if (i == 5) {
                a.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, float f) {
        }
    }
}
