package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.ab3;
import defpackage.bf3;
import defpackage.by1;
import defpackage.c1;
import defpackage.di1;
import defpackage.e0;
import defpackage.ge3;
import defpackage.kj0;
import defpackage.la2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.pi1;
import defpackage.vc3;
import defpackage.y6;
import defpackage.ya2;
import defpackage.yi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a extends y6 {
    private boolean A;
    private di1 B;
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: com.google.android.material.bottomsheet.a$a, reason: collision with other inner class name */
    class C0066a implements by1 {
        C0066a() {
        }

        @Override // defpackage.by1
        public bf3 a(View view, bf3 bf3Var) {
            if (a.this.z != null) {
                a.this.r.H0(a.this.z);
            }
            if (bf3Var != null) {
                a aVar = a.this;
                aVar.z = new f(aVar.u, bf3Var, null);
                a.this.z.e(a.this.getWindow());
                a.this.r.c0(a.this.z);
            }
            return bf3Var;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            if (aVar.w && aVar.isShowing() && a.this.w()) {
                a.this.cancel();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends e0 {
        c() {
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            super.g(view, c1Var);
            if (!a.this.w) {
                c1Var.z0(false);
            } else {
                c1Var.a(1048576);
                c1Var.z0(true);
            }
        }

        @Override // defpackage.e0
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class f extends BottomSheetBehavior.g {
        private final Boolean a;
        private final bf3 b;
        private Window c;
        private boolean d;

        /* synthetic */ f(View view, bf3 bf3Var, C0066a c0066a) {
            this(view, bf3Var);
        }

        private void d(View view) {
            if (view.getTop() < this.b.m()) {
                Window window = this.c;
                if (window != null) {
                    Boolean bool = this.a;
                    kj0.f(window, bool == null ? this.d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.b.m() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.c;
                if (window2 != null) {
                    kj0.f(window2, this.d);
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
                this.d = ge3.b(window, window.getDecorView()).b();
            }
        }

        private f(View view, bf3 bf3Var) {
            this.b = bf3Var;
            yi1 t0 = BottomSheetBehavior.q0(view).t0();
            ColorStateList D = t0 != null ? t0.D() : view.getBackgroundTintList();
            if (D != null) {
                this.a = Boolean.valueOf(pi1.h(D.getDefaultColor()));
                return;
            }
            Integer h = vc3.h(view);
            if (h != null) {
                this.a = Boolean.valueOf(pi1.h(h.intValue()));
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
        t();
    }

    private static int j(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(m92.e, typedValue, true) ? typedValue.resourceId : lb2.g;
    }

    private FrameLayout q() {
        if (this.s == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), ya2.b, null);
            this.s = frameLayout;
            this.t = (CoordinatorLayout) frameLayout.findViewById(la2.e);
            FrameLayout frameLayout2 = (FrameLayout) this.s.findViewById(la2.f);
            this.u = frameLayout2;
            BottomSheetBehavior q0 = BottomSheetBehavior.q0(frameLayout2);
            this.r = q0;
            q0.c0(this.C);
            this.r.U0(this.w);
            this.B = new di1(this.r, this.u);
        }
        return this.s;
    }

    private void t() {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{m92.w});
        this.A = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
    }

    private void x() {
        di1 di1Var = this.B;
        if (di1Var == null) {
            return;
        }
        if (this.w) {
            di1Var.c();
        } else {
            di1Var.f();
        }
    }

    private View y(int i, View view, ViewGroup.LayoutParams layoutParams) {
        q();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.s.findViewById(la2.e);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.A) {
            ab3.t0(this.s, new C0066a());
        }
        this.u.removeAllViews();
        if (layoutParams == null) {
            this.u.addView(view);
        } else {
            this.u.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(la2.y0).setOnClickListener(new b());
        ab3.j0(this.u, new c());
        this.u.setOnTouchListener(new d());
        return this.s;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior r = r();
        if (!this.v || r.u0() == 5) {
            super.cancel();
        } else {
            r.c1(5);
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
            ge3.c(window, !z);
            f fVar = this.z;
            if (fVar != null) {
                fVar.e(window);
            }
        }
        x();
    }

    @Override // defpackage.y6, defpackage.u40, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        f fVar = this.z;
        if (fVar != null) {
            fVar.e(null);
        }
        di1 di1Var = this.B;
        if (di1Var != null) {
            di1Var.f();
        }
    }

    @Override // defpackage.u40, android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.r;
        if (bottomSheetBehavior == null || bottomSheetBehavior.u0() != 5) {
            return;
        }
        this.r.c1(4);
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
                bottomSheetBehavior.U0(z);
            }
            if (getWindow() != null) {
                x();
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

    @Override // defpackage.y6, defpackage.u40, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(y(i, null, null));
    }

    void v() {
        this.r.H0(this.C);
    }

    boolean w() {
        if (!this.y) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.x = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            this.y = true;
        }
        return this.x;
    }

    @Override // defpackage.y6, defpackage.u40, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(y(0, view, null));
    }

    @Override // defpackage.y6, defpackage.u40, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(y(0, view, layoutParams));
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
