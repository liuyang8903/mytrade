package com.google.android.material.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import defpackage.b0;
import defpackage.b22;
import defpackage.c02;
import defpackage.ix2;
import defpackage.j1;
import defpackage.m1;
import defpackage.qd1;
import defpackage.w12;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {
    private static final int y = b22.t;
    private final AccessibilityManager p;
    private BottomSheetBehavior q;
    private boolean r;
    private boolean s;
    private boolean t;
    private final String u;
    private final String v;
    private final String w;
    private final BottomSheetBehavior.g x;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends b0 {
        b() {
        }

        @Override // defpackage.b0
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                BottomSheetDragHandleView.this.g();
            }
        }
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.h);
    }

    private void f(String str) {
        if (this.p == null) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
        obtain.getText().add(str);
        this.p.sendAccessibilityEvent(obtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        boolean z = false;
        if (!this.s) {
            return false;
        }
        f(this.w);
        if (!this.q.z0() && !this.q.e1()) {
            z = true;
        }
        int u0 = this.q.u0();
        int i = 6;
        if (u0 == 4) {
            if (!z) {
                i = 3;
            }
        } else if (u0 != 3) {
            i = this.t ? 3 : 4;
        } else if (!z) {
            i = 4;
        }
        this.q.Y0(i);
        return true;
    }

    private BottomSheetBehavior h() {
        View view = this;
        while (true) {
            view = i(view);
            if (view == null) {
                return null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.e) {
                CoordinatorLayout.Behavior f = ((CoordinatorLayout.e) layoutParams).f();
                if (f instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) f;
                }
            }
        }
    }

    private static View i(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i) {
        if (i == 4) {
            this.t = true;
        } else if (i == 3) {
            this.t = false;
        }
        ix2.m0(this, j1.a.i, this.t ? this.u : this.v, new m1() { // from class: eg
            @Override // defpackage.m1
            public final boolean a(View view, m1.a aVar) {
                boolean g;
                g = BottomSheetDragHandleView.this.g();
                return g;
            }
        });
    }

    private void k() {
        this.s = this.r && this.q != null;
        ix2.A0(this, this.q == null ? 2 : 1);
        setClickable(this.s);
    }

    private void setBottomSheetBehavior(BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior bottomSheetBehavior2 = this.q;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.F0(this.x);
            this.q.K0(null);
        }
        this.q = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.K0(this);
            j(this.q.u0());
            this.q.c0(this.x);
        }
        k();
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z) {
        this.r = z;
        k();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBottomSheetBehavior(h());
        AccessibilityManager accessibilityManager = this.p;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(this.p.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.p;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet, int i) {
        super(qd1.c(context, attributeSet, i, y), attributeSet, i);
        this.u = getResources().getString(w12.b);
        this.v = getResources().getString(w12.a);
        this.w = getResources().getString(w12.d);
        this.x = new a();
        this.p = (AccessibilityManager) getContext().getSystemService("accessibility");
        k();
        ix2.q0(this, new b());
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends BottomSheetBehavior.g {
        a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(View view, int i) {
            BottomSheetDragHandleView.this.j(i);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, float f) {
        }
    }
}
