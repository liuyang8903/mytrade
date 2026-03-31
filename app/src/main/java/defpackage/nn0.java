package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import defpackage.js0;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class nn0 extends e0 {
    private static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final js0.a o = new a();
    private static final js0.b p = new b();
    private final AccessibilityManager h;
    private final View i;
    private c j;
    private final Rect d = new Rect();
    private final Rect e = new Rect();
    private final Rect f = new Rect();
    private final int[] g = new int[2];
    int k = Integer.MIN_VALUE;
    int l = Integer.MIN_VALUE;
    private int m = Integer.MIN_VALUE;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements js0.a {
        a() {
        }

        @Override // js0.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c1 c1Var, Rect rect) {
            c1Var.m(rect);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements js0.b {
        b() {
        }

        @Override // js0.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public c1 a(cs2 cs2Var, int i) {
            return (c1) cs2Var.t(i);
        }

        @Override // js0.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(cs2 cs2Var) {
            return cs2Var.s();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class c extends d1 {
        c() {
        }

        @Override // defpackage.d1
        public c1 b(int i) {
            return c1.h0(nn0.this.J(i));
        }

        @Override // defpackage.d1
        public c1 d(int i) {
            int i2 = i == 2 ? nn0.this.k : nn0.this.l;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i2);
        }

        @Override // defpackage.d1
        public boolean f(int i, int i2, Bundle bundle) {
            return nn0.this.R(i, i2, bundle);
        }
    }

    public nn0(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (ab3.x(view) == 0) {
            ab3.q0(view, 1);
        }
    }

    private static Rect D(View view, int i, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean G(Rect rect) {
        if (rect == null || rect.isEmpty() || this.i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int H(int i) {
        if (i == 19) {
            return 33;
        }
        if (i != 21) {
            return i != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean I(int i, Rect rect) {
        c1 c1Var;
        cs2 y = y();
        int i2 = this.l;
        c1 c1Var2 = i2 == Integer.MIN_VALUE ? null : (c1) y.g(i2);
        if (i == 1 || i == 2) {
            c1Var = (c1) js0.d(y, p, o, c1Var2, i, ab3.z(this.i) == 1, false);
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i3 = this.l;
            if (i3 != Integer.MIN_VALUE) {
                z(i3, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.i, i, rect2);
            }
            c1Var = (c1) js0.c(y, p, o, c1Var2, rect2, i);
        }
        return V(c1Var != null ? y.o(y.m(c1Var)) : Integer.MIN_VALUE);
    }

    private boolean S(int i, int i2, Bundle bundle) {
        return i2 != 1 ? i2 != 2 ? i2 != 64 ? i2 != 128 ? L(i, i2, bundle) : n(i) : U(i) : o(i) : V(i);
    }

    private boolean T(int i, Bundle bundle) {
        return ab3.Y(this.i, i, bundle);
    }

    private boolean U(int i) {
        int i2;
        if (!this.h.isEnabled() || !this.h.isTouchExplorationEnabled() || (i2 = this.k) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            n(i2);
        }
        this.k = i;
        this.i.invalidate();
        W(i, 32768);
        return true;
    }

    private void X(int i) {
        int i2 = this.m;
        if (i2 == i) {
            return;
        }
        this.m = i;
        W(i, ChatMessage.IS_IMAGE);
        W(i2, ChatMessage.NOT_SENT);
    }

    private boolean n(int i) {
        if (this.k != i) {
            return false;
        }
        this.k = Integer.MIN_VALUE;
        this.i.invalidate();
        W(i, 65536);
        return true;
    }

    private boolean p() {
        int i = this.l;
        return i != Integer.MIN_VALUE && L(i, 16, null);
    }

    private AccessibilityEvent q(int i, int i2) {
        return i != -1 ? r(i, i2) : s(i2);
    }

    private AccessibilityEvent r(int i, int i2) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        c1 J = J(i);
        obtain.getText().add(J.H());
        obtain.setContentDescription(J.v());
        obtain.setScrollable(J.b0());
        obtain.setPassword(J.a0());
        obtain.setEnabled(J.T());
        obtain.setChecked(J.Q());
        N(i, obtain);
        if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        obtain.setClassName(J.s());
        e1.c(obtain, this.i, i);
        obtain.setPackageName(this.i.getContext().getPackageName());
        return obtain;
    }

    private AccessibilityEvent s(int i) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
        this.i.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    private c1 t(int i) {
        c1 g0 = c1.g0();
        g0.A0(true);
        g0.C0(true);
        g0.u0("android.view.View");
        Rect rect = n;
        g0.p0(rect);
        g0.q0(rect);
        g0.M0(this.i);
        P(i, g0);
        if (g0.H() == null && g0.v() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        g0.m(this.e);
        if (this.e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int k = g0.k();
        if ((k & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((k & ChatMessage.IS_IMAGE) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        g0.K0(this.i.getContext().getPackageName());
        g0.V0(this.i, i);
        if (this.k == i) {
            g0.n0(true);
            g0.a(ChatMessage.IS_IMAGE);
        } else {
            g0.n0(false);
            g0.a(64);
        }
        boolean z = this.l == i;
        if (z) {
            g0.a(2);
        } else if (g0.V()) {
            g0.a(1);
        }
        g0.D0(z);
        this.i.getLocationOnScreen(this.g);
        g0.n(this.d);
        if (this.d.equals(rect)) {
            g0.m(this.d);
            if (g0.b != -1) {
                c1 g02 = c1.g0();
                for (int i2 = g0.b; i2 != -1; i2 = g02.b) {
                    g02.N0(this.i, -1);
                    g02.p0(n);
                    P(i2, g02);
                    g02.m(this.e);
                    Rect rect2 = this.d;
                    Rect rect3 = this.e;
                    rect2.offset(rect3.left, rect3.top);
                }
                g02.k0();
            }
            this.d.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
        }
        if (this.i.getLocalVisibleRect(this.f)) {
            this.f.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
            if (this.d.intersect(this.f)) {
                g0.q0(this.d);
                if (G(this.d)) {
                    g0.Z0(true);
                }
            }
        }
        return g0;
    }

    private c1 u() {
        c1 i0 = c1.i0(this.i);
        ab3.W(this.i, i0);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (i0.r() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            i0.d(this.i, ((Integer) arrayList.get(i)).intValue());
        }
        return i0;
    }

    private cs2 y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        cs2 cs2Var = new cs2();
        for (int i = 0; i < arrayList.size(); i++) {
            cs2Var.p(((Integer) arrayList.get(i)).intValue(), t(((Integer) arrayList.get(i)).intValue()));
        }
        return cs2Var;
    }

    private void z(int i, Rect rect) {
        J(i).m(rect);
    }

    public final int A() {
        return this.l;
    }

    protected abstract int B(float f, float f2);

    protected abstract void C(List list);

    public final void E(int i) {
        F(i, 0);
    }

    public final void F(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = this.i.getParent()) == null) {
            return;
        }
        AccessibilityEvent q = q(i, 2048);
        f0.b(q, i2);
        parent.requestSendAccessibilityEvent(this.i, q);
    }

    c1 J(int i) {
        return i == -1 ? u() : t(i);
    }

    public final void K(boolean z, int i, Rect rect) {
        int i2 = this.l;
        if (i2 != Integer.MIN_VALUE) {
            o(i2);
        }
        if (z) {
            I(i, rect);
        }
    }

    protected abstract boolean L(int i, int i2, Bundle bundle);

    protected abstract void P(int i, c1 c1Var);

    boolean R(int i, int i2, Bundle bundle) {
        return i != -1 ? S(i, i2, bundle) : T(i2, bundle);
    }

    public final boolean V(int i) {
        int i2;
        if ((!this.i.isFocused() && !this.i.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            o(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i;
        Q(i, true);
        W(i, 8);
        return true;
    }

    public final boolean W(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = this.i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.i, q(i, i2));
    }

    @Override // defpackage.e0
    public d1 b(View view) {
        if (this.j == null) {
            this.j = new c();
        }
        return this.j;
    }

    @Override // defpackage.e0
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        M(accessibilityEvent);
    }

    @Override // defpackage.e0
    public void g(View view, c1 c1Var) {
        super.g(view, c1Var);
        O(c1Var);
    }

    public final boolean o(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        Q(i, false);
        W(i, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (this.h.isEnabled() && this.h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.m == Integer.MIN_VALUE) {
                    return false;
                }
                X(Integer.MIN_VALUE);
                return true;
            }
            int B = B(motionEvent.getX(), motionEvent.getY());
            X(B);
            if (B != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean w(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int H = H(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i < repeatCount && I(H, null)) {
                                    i++;
                                    z = true;
                                }
                                return z;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return I(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return I(1, null);
                }
            }
        }
        return false;
    }

    public final int x() {
        return this.k;
    }

    protected void M(AccessibilityEvent accessibilityEvent) {
    }

    protected void O(c1 c1Var) {
    }

    protected void N(int i, AccessibilityEvent accessibilityEvent) {
    }

    protected void Q(int i, boolean z) {
    }
}
