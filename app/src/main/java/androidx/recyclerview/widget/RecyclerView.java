package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.t;
import androidx.recyclerview.widget.u;
import defpackage.b02;
import defpackage.f22;
import defpackage.g03;
import defpackage.ix2;
import defpackage.j1;
import defpackage.jm1;
import defpackage.km1;
import defpackage.mg1;
import defpackage.n02;
import defpackage.ow1;
import defpackage.px2;
import defpackage.xq2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements jm1 {
    private static final int[] N0 = {R.attr.nestedScrollingEnabled};
    static final boolean O0;
    static final boolean P0;
    static final boolean Q0;
    static final boolean R0;
    private static final boolean S0;
    private static final boolean T0;
    private static final Class[] U0;
    static final Interpolator V0;
    final ArrayList A;
    androidx.recyclerview.widget.p A0;
    private final ArrayList B;
    private k B0;
    private s C;
    private final int[] C0;
    boolean D;
    private km1 D0;
    boolean E;
    private final int[] E0;
    boolean F;
    private final int[] F0;
    boolean G;
    final int[] G0;
    private int H;
    final List H0;
    boolean I;
    private Runnable I0;
    boolean J;
    private boolean J0;
    private boolean K;
    private int K0;
    private int L;
    private int L0;
    boolean M;
    private final u.b M0;
    private final AccessibilityManager N;
    private List O;
    boolean P;
    boolean Q;
    private int R;
    private int S;
    private l T;
    private EdgeEffect U;
    private EdgeEffect V;
    private EdgeEffect W;
    private EdgeEffect a0;
    m b0;
    private int c0;
    private int d0;
    private VelocityTracker e0;
    private int f0;
    private int g0;
    private int h0;
    private int i0;
    private int j0;
    private r k0;
    private final int l0;
    private final x m;
    private final int m0;
    final v n;
    private float n0;
    SavedState o;
    private float o0;
    androidx.recyclerview.widget.a p;
    private boolean p0;
    androidx.recyclerview.widget.c q;
    final c0 q0;
    final androidx.recyclerview.widget.u r;
    androidx.recyclerview.widget.h r0;
    boolean s;
    h.b s0;
    final Runnable t;
    final a0 t0;
    final Rect u;
    private t u0;
    private final Rect v;
    private List v0;
    final RectF w;
    boolean w0;
    h x;
    boolean x0;
    p y;
    private m.b y0;
    final List z;
    boolean z0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.G || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.D) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.J) {
                recyclerView2.I = true;
            } else {
                recyclerView2.v();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a0 {
        private SparseArray b;
        int m;
        long n;
        int o;
        int p;
        int q;
        int a = -1;
        int c = 0;
        int d = 0;
        int e = 1;
        int f = 0;
        boolean g = false;
        boolean h = false;
        boolean i = false;
        boolean j = false;
        boolean k = false;
        boolean l = false;

        void a(int i) {
            if ((this.e & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.e));
        }

        public int b() {
            return this.h ? this.c - this.d : this.f;
        }

        public int c() {
            return this.a;
        }

        public boolean d() {
            return this.a != -1;
        }

        public boolean e() {
            return this.h;
        }

        void f(h hVar) {
            this.e = 1;
            this.f = hVar.a();
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public boolean g() {
            return this.l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.a + ", mData=" + this.b + ", mItemCount=" + this.f + ", mIsMeasuring=" + this.j + ", mPreviousLayoutItemCount=" + this.c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.d + ", mStructureChanged=" + this.g + ", mInPreLayout=" + this.h + ", mRunSimpleAnimations=" + this.k + ", mRunPredictiveAnimations=" + this.l + '}';
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = RecyclerView.this.b0;
            if (mVar != null) {
                mVar.v();
            }
            RecyclerView.this.z0 = false;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class b0 {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c0 implements Runnable {
        private int m;
        private int n;
        OverScroller o;
        Interpolator p;
        private boolean q;
        private boolean r;

        c0() {
            Interpolator interpolator = RecyclerView.V0;
            this.p = interpolator;
            this.q = false;
            this.r = false;
            this.o = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i, int i2) {
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                abs = abs2;
            }
            return Math.min((int) (((abs / width) + 1.0f) * 300.0f), 2000);
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            ix2.i0(RecyclerView.this, this);
        }

        public void b(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.n = 0;
            this.m = 0;
            Interpolator interpolator = this.p;
            Interpolator interpolator2 = RecyclerView.V0;
            if (interpolator != interpolator2) {
                this.p = interpolator2;
                this.o = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.o.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        void d() {
            if (this.q) {
                this.r = true;
            } else {
                c();
            }
        }

        public void e(int i, int i2, int i3, Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = a(i, i2);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.V0;
            }
            if (this.p != interpolator) {
                this.p = interpolator;
                this.o = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.n = 0;
            this.m = 0;
            RecyclerView.this.setScrollState(2);
            this.o.startScroll(0, 0, i, i2, i4);
            if (Build.VERSION.SDK_INT < 23) {
                this.o.computeScrollOffset();
            }
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.o.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.y == null) {
                f();
                return;
            }
            this.r = false;
            this.q = true;
            recyclerView.v();
            OverScroller overScroller = this.o;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i3 = currX - this.m;
                int i4 = currY - this.n;
                this.m = currX;
                this.n = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.G0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.G(i3, i4, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.G0;
                    i3 -= iArr2[0];
                    i4 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.u(i3, i4);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.x != null) {
                    int[] iArr3 = recyclerView3.G0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.l1(i3, i4, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.G0;
                    int i5 = iArr4[0];
                    int i6 = iArr4[1];
                    i3 -= i5;
                    i4 -= i6;
                    z zVar = recyclerView4.y.g;
                    if (zVar != null && !zVar.g() && zVar.h()) {
                        int b = RecyclerView.this.t0.b();
                        if (b == 0) {
                            zVar.r();
                        } else if (zVar.f() >= b) {
                            zVar.p(b - 1);
                            zVar.j(i5, i6);
                        } else {
                            zVar.j(i5, i6);
                        }
                    }
                    i2 = i6;
                    i = i5;
                } else {
                    i = 0;
                    i2 = 0;
                }
                int i7 = i3;
                int i8 = i4;
                if (!RecyclerView.this.A.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.G0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.H(i, i2, i7, i8, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.G0;
                int i9 = i7 - iArr6[0];
                int i10 = i8 - iArr6[1];
                if (i != 0 || i2 != 0) {
                    recyclerView6.J(i, i2);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i9 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i10 != 0));
                z zVar2 = RecyclerView.this.y.g;
                if ((zVar2 == null || !zVar2.g()) && z) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i11 = i9 < 0 ? -currVelocity : i9 > 0 ? currVelocity : 0;
                        if (i10 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i10 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.a(i11, currVelocity);
                    }
                    if (RecyclerView.R0) {
                        RecyclerView.this.s0.b();
                    }
                } else {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.h hVar = recyclerView7.r0;
                    if (hVar != null) {
                        hVar.f(recyclerView7, i, i2);
                    }
                }
            }
            z zVar3 = RecyclerView.this.y.g;
            if (zVar3 != null && zVar3.g()) {
                zVar3.j(0, 0);
            }
            this.q = false;
            if (this.r) {
                c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.y1(1);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements u.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.u.b
        public void a(d0 d0Var) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.y.s1(d0Var.a, recyclerView.n);
        }

        @Override // androidx.recyclerview.widget.u.b
        public void b(d0 d0Var, m.c cVar, m.c cVar2) {
            RecyclerView.this.m(d0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.u.b
        public void c(d0 d0Var, m.c cVar, m.c cVar2) {
            RecyclerView.this.n.J(d0Var);
            RecyclerView.this.o(d0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.u.b
        public void d(d0 d0Var, m.c cVar, m.c cVar2) {
            d0Var.I(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.P) {
                if (recyclerView.b0.b(d0Var, d0Var, cVar, cVar2)) {
                    RecyclerView.this.Q0();
                }
            } else if (recyclerView.b0.d(d0Var, cVar, cVar2)) {
                RecyclerView.this.Q0();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class d0 {
        private static final List t = Collections.EMPTY_LIST;
        public final View a;
        WeakReference b;
        int j;
        RecyclerView r;
        h s;
        int c = -1;
        int d = -1;
        long e = -1;
        int f = -1;
        int g = -1;
        d0 h = null;
        d0 i = null;
        List k = null;
        List l = null;
        private int m = 0;
        v n = null;
        boolean o = false;
        private int p = 0;
        int q = -1;

        public d0(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.a = view;
        }

        private void g() {
            if (this.k == null) {
                ArrayList arrayList = new ArrayList();
                this.k = arrayList;
                this.l = Collections.unmodifiableList(arrayList);
            }
        }

        boolean A() {
            return (this.j & 2) != 0;
        }

        boolean B() {
            return (this.j & 2) != 0;
        }

        void C(int i, boolean z) {
            if (this.d == -1) {
                this.d = this.c;
            }
            if (this.g == -1) {
                this.g = this.c;
            }
            if (z) {
                this.g += i;
            }
            this.c += i;
            if (this.a.getLayoutParams() != null) {
                ((LayoutParams) this.a.getLayoutParams()).c = true;
            }
        }

        void D(RecyclerView recyclerView) {
            int i = this.q;
            if (i != -1) {
                this.p = i;
            } else {
                this.p = ix2.A(this.a);
            }
            recyclerView.o1(this, 4);
        }

        void E(RecyclerView recyclerView) {
            recyclerView.o1(this, this.p);
            this.p = 0;
        }

        void F() {
            this.j = 0;
            this.c = -1;
            this.d = -1;
            this.e = -1L;
            this.g = -1;
            this.m = 0;
            this.h = null;
            this.i = null;
            d();
            this.p = 0;
            this.q = -1;
            RecyclerView.s(this);
        }

        void G() {
            if (this.d == -1) {
                this.d = this.c;
            }
        }

        void H(int i, int i2) {
            this.j = (i & i2) | (this.j & (~i2));
        }

        public final void I(boolean z) {
            int i = this.m;
            int i2 = z ? i - 1 : i + 1;
            this.m = i2;
            if (i2 < 0) {
                this.m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.j |= 16;
            } else if (z && i2 == 0) {
                this.j &= -17;
            }
        }

        void J(v vVar, boolean z) {
            this.n = vVar;
            this.o = z;
        }

        boolean K() {
            return (this.j & 16) != 0;
        }

        boolean L() {
            return (this.j & ChatMessage.IS_IMAGE) != 0;
        }

        void M() {
            this.n.J(this);
        }

        boolean N() {
            return (this.j & 32) != 0;
        }

        void a(Object obj) {
            if (obj == null) {
                b(1024);
            } else if ((1024 & this.j) == 0) {
                g();
                this.k.add(obj);
            }
        }

        void b(int i) {
            this.j = i | this.j;
        }

        void c() {
            this.d = -1;
            this.g = -1;
        }

        void d() {
            List list = this.k;
            if (list != null) {
                list.clear();
            }
            this.j &= -1025;
        }

        void e() {
            this.j &= -33;
        }

        void f() {
            this.j &= -257;
        }

        boolean h() {
            return (this.j & 16) == 0 && ix2.S(this.a);
        }

        void i(int i, int i2, boolean z) {
            b(8);
            C(i2, z);
            this.c = i;
        }

        public final int j() {
            RecyclerView recyclerView = this.r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.d0(this);
        }

        public final int k() {
            return l();
        }

        public final int l() {
            RecyclerView recyclerView;
            h adapter;
            int d0;
            if (this.s == null || (recyclerView = this.r) == null || (adapter = recyclerView.getAdapter()) == null || (d0 = this.r.d0(this)) == -1) {
                return -1;
            }
            return adapter.h(this.s, this, d0);
        }

        public final long m() {
            return this.e;
        }

        public final int n() {
            return this.f;
        }

        public final int o() {
            int i = this.g;
            return i == -1 ? this.c : i;
        }

        public final int p() {
            return this.d;
        }

        List q() {
            if ((this.j & 1024) != 0) {
                return t;
            }
            List list = this.k;
            return (list == null || list.size() == 0) ? t : this.l;
        }

        boolean r(int i) {
            return (i & this.j) != 0;
        }

        boolean s() {
            return (this.j & ChatMessage.OVERRIDE) != 0 || v();
        }

        boolean t() {
            return (this.a.getParent() == null || this.a.getParent() == this.r) ? false : true;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.c + " id=" + this.e + ", oldPos=" + this.d + ", pLpos:" + this.g);
            if (y()) {
                sb.append(" scrap ");
                sb.append(this.o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (v()) {
                sb.append(" invalid");
            }
            if (!u()) {
                sb.append(" unbound");
            }
            if (B()) {
                sb.append(" update");
            }
            if (x()) {
                sb.append(" removed");
            }
            if (L()) {
                sb.append(" ignored");
            }
            if (z()) {
                sb.append(" tmpDetached");
            }
            if (!w()) {
                sb.append(" not recyclable(" + this.m + ")");
            }
            if (s()) {
                sb.append(" undefined adapter position");
            }
            if (this.a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        boolean u() {
            return (this.j & 1) != 0;
        }

        boolean v() {
            return (this.j & 4) != 0;
        }

        public final boolean w() {
            return (this.j & 16) == 0 && !ix2.S(this.a);
        }

        boolean x() {
            return (this.j & 8) != 0;
        }

        boolean y() {
            return this.n != null;
        }

        boolean z() {
            return (this.j & ChatMessage.NOT_SENT) != 0;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements c.b {
        e() {
        }

        @Override // androidx.recyclerview.widget.c.b
        public View a(int i) {
            return RecyclerView.this.getChildAt(i);
        }

        @Override // androidx.recyclerview.widget.c.b
        public void b(View view) {
            d0 i0 = RecyclerView.i0(view);
            if (i0 != null) {
                i0.D(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.c.b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.c.b
        public void d() {
            int c = c();
            for (int i = 0; i < c; i++) {
                View a = a(i);
                RecyclerView.this.A(a);
                a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.c.b
        public int e(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.c.b
        public d0 f(View view) {
            return RecyclerView.i0(view);
        }

        @Override // androidx.recyclerview.widget.c.b
        public void g(int i) {
            d0 i0;
            View a = a(i);
            if (a != null && (i0 = RecyclerView.i0(a)) != null) {
                if (i0.z() && !i0.L()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + i0 + RecyclerView.this.Q());
                }
                i0.b(ChatMessage.NOT_SENT);
            }
            RecyclerView.this.detachViewFromParent(i);
        }

        @Override // androidx.recyclerview.widget.c.b
        public void h(View view) {
            d0 i0 = RecyclerView.i0(view);
            if (i0 != null) {
                i0.E(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.c.b
        public void i(View view, int i) {
            RecyclerView.this.addView(view, i);
            RecyclerView.this.z(view);
        }

        @Override // androidx.recyclerview.widget.c.b
        public void j(int i) {
            View childAt = RecyclerView.this.getChildAt(i);
            if (childAt != null) {
                RecyclerView.this.A(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i);
        }

        @Override // androidx.recyclerview.widget.c.b
        public void k(View view, int i, ViewGroup.LayoutParams layoutParams) {
            d0 i0 = RecyclerView.i0(view);
            if (i0 != null) {
                if (!i0.z() && !i0.L()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + i0 + RecyclerView.this.Q());
                }
                i0.f();
            }
            RecyclerView.this.attachViewToParent(view, i, layoutParams);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f implements a.InterfaceC0034a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0034a
        public void a(int i, int i2) {
            RecyclerView.this.G0(i, i2);
            RecyclerView.this.w0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0034a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0034a
        public void c(int i, int i2, Object obj) {
            RecyclerView.this.B1(i, i2, obj);
            RecyclerView.this.x0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0034a
        public void d(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0034a
        public d0 e(int i) {
            d0 b0 = RecyclerView.this.b0(i, true);
            if (b0 == null || RecyclerView.this.q.n(b0.a)) {
                return null;
            }
            return b0;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0034a
        public void f(int i, int i2) {
            RecyclerView.this.H0(i, i2, false);
            RecyclerView.this.w0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0034a
        public void g(int i, int i2) {
            RecyclerView.this.F0(i, i2);
            RecyclerView.this.w0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0034a
        public void h(int i, int i2) {
            RecyclerView.this.H0(i, i2, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.w0 = true;
            recyclerView.t0.d += i2;
        }

        void i(a.b bVar) {
            int i = bVar.a;
            if (i == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.y.X0(recyclerView, bVar.b, bVar.d);
                return;
            }
            if (i == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.y.a1(recyclerView2, bVar.b, bVar.d);
            } else if (i == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.y.c1(recyclerView3, bVar.b, bVar.d, bVar.c);
            } else {
                if (i != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.y.Z0(recyclerView4, bVar.b, bVar.d, 1);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class g {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h.a.values().length];
            a = iArr;
            try {
                iArr[h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class i extends Observable {
        i() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).e(i, i2, 1);
            }
        }

        public void d(int i, int i2) {
            e(i, i2, null);
        }

        public void e(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).c(i, i2, obj);
            }
        }

        public void f(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).d(i, i2);
            }
        }

        public void g(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).f(i, i2);
            }
        }

        public void h() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).g();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface k {
        int a(int i, int i2);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class l {
        protected EdgeEffect a(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class n implements m.b {
        n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m.b
        public void a(d0 d0Var) {
            d0Var.I(true);
            if (d0Var.h != null && d0Var.i == null) {
                d0Var.h = null;
            }
            d0Var.i = null;
            if (d0Var.K() || RecyclerView.this.Z0(d0Var.a) || !d0Var.z()) {
                return;
            }
            RecyclerView.this.removeDetachedView(d0Var.a, false);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface q {
        void b(View view);

        void d(View view);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class r {
        public abstract boolean a(int i, int i2);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface s {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean c(RecyclerView recyclerView, MotionEvent motionEvent);

        void e(boolean z);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class u {
        SparseArray a = new SparseArray();
        private int b = 0;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static class a {
            final ArrayList a = new ArrayList();
            int b = 5;
            long c = 0;
            long d = 0;

            a() {
            }
        }

        private a g(int i) {
            a aVar = (a) this.a.get(i);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.a.put(i, aVar2);
            return aVar2;
        }

        void a() {
            this.b++;
        }

        public void b() {
            for (int i = 0; i < this.a.size(); i++) {
                ((a) this.a.valueAt(i)).a.clear();
            }
        }

        void c() {
            this.b--;
        }

        void d(int i, long j) {
            a g = g(i);
            g.d = j(g.d, j);
        }

        void e(int i, long j) {
            a g = g(i);
            g.c = j(g.c, j);
        }

        public d0 f(int i) {
            a aVar = (a) this.a.get(i);
            if (aVar == null || aVar.a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = aVar.a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((d0) arrayList.get(size)).t()) {
                    return (d0) arrayList.remove(size);
                }
            }
            return null;
        }

        void h(h hVar, h hVar2, boolean z) {
            if (hVar != null) {
                c();
            }
            if (!z && this.b == 0) {
                b();
            }
            if (hVar2 != null) {
                a();
            }
        }

        public void i(d0 d0Var) {
            int n = d0Var.n();
            ArrayList arrayList = g(n).a;
            if (((a) this.a.get(n)).b <= arrayList.size()) {
                return;
            }
            d0Var.F();
            arrayList.add(d0Var);
        }

        long j(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        boolean k(int i, long j, long j2) {
            long j3 = g(i).d;
            return j3 == 0 || j + j3 < j2;
        }

        boolean l(int i, long j, long j2) {
            long j3 = g(i).c;
            return j3 == 0 || j + j3 < j2;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface w {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class x extends j {
        x() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            RecyclerView.this.p(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.t0.g = true;
            recyclerView.T0(true);
            if (RecyclerView.this.p.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void c(int i, int i2, Object obj) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.p.r(i, i2, obj)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i, int i2) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.p.s(i, i2)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void e(int i, int i2, int i3) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.p.t(i, i2, i3)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i, int i2) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.p.u(i, i2)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void g() {
            h hVar;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.o == null || (hVar = recyclerView.x) == null || !hVar.f()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        void h() {
            if (RecyclerView.Q0) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.E && recyclerView.D) {
                    ix2.i0(recyclerView, recyclerView.t);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.M = true;
            recyclerView2.requestLayout();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class z {
        private RecyclerView b;
        private p c;
        private boolean d;
        private boolean e;
        private View f;
        private boolean h;
        private int a = -1;
        private final a g = new a(0, 0);

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static class a {
            private int a;
            private int b;
            private int c;
            private int d;
            private Interpolator e;
            private boolean f;
            private int g;

            public a(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.e != null && this.c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.d >= 0;
            }

            public void b(int i) {
                this.d = i;
            }

            void c(RecyclerView recyclerView) {
                int i = this.d;
                if (i >= 0) {
                    this.d = -1;
                    recyclerView.z0(i);
                    this.f = false;
                } else {
                    if (!this.f) {
                        this.g = 0;
                        return;
                    }
                    e();
                    recyclerView.q0.e(this.a, this.b, this.c, this.e);
                    int i2 = this.g + 1;
                    this.g = i2;
                    if (i2 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f = false;
                }
            }

            public void d(int i, int i2, int i3, Interpolator interpolator) {
                this.a = i;
                this.b = i2;
                this.c = i3;
                this.e = interpolator;
                this.f = true;
            }

            public a(int i, int i2, int i3, Interpolator interpolator) {
                this.d = -1;
                this.f = false;
                this.g = 0;
                this.a = i;
                this.b = i2;
                this.c = i3;
                this.e = interpolator;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public interface b {
            PointF d(int i);
        }

        public PointF a(int i) {
            Object e = e();
            if (e instanceof b) {
                return ((b) e).d(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i) {
            return this.b.y.I(i);
        }

        public int c() {
            return this.b.y.P();
        }

        public int d(View view) {
            return this.b.g0(view);
        }

        public p e() {
            return this.c;
        }

        public int f() {
            return this.a;
        }

        public boolean g() {
            return this.d;
        }

        public boolean h() {
            return this.e;
        }

        protected void i(PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float sqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        void j(int i, int i2) {
            PointF a2;
            RecyclerView recyclerView = this.b;
            if (this.a == -1 || recyclerView == null) {
                r();
            }
            if (this.d && this.f == null && this.c != null && (a2 = a(this.a)) != null) {
                float f = a2.x;
                if (f != 0.0f || a2.y != 0.0f) {
                    recyclerView.l1((int) Math.signum(f), (int) Math.signum(a2.y), null);
                }
            }
            this.d = false;
            View view = this.f;
            if (view != null) {
                if (d(view) == this.a) {
                    o(this.f, recyclerView.t0, this.g);
                    this.g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f = null;
                }
            }
            if (this.e) {
                l(i, i2, recyclerView.t0, this.g);
                boolean a3 = this.g.a();
                this.g.c(recyclerView);
                if (a3 && this.e) {
                    this.d = true;
                    recyclerView.q0.d();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f = view;
            }
        }

        protected abstract void l(int i, int i2, a0 a0Var, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, a0 a0Var, a aVar);

        public void p(int i) {
            this.a = i;
        }

        void q(RecyclerView recyclerView, p pVar) {
            recyclerView.q0.f();
            if (this.h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.b = recyclerView;
            this.c = pVar;
            int i = this.a;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.t0.a = i;
            this.e = true;
            this.d = true;
            this.f = b(f());
            m();
            this.b.q0.d();
            this.h = true;
        }

        protected final void r() {
            if (this.e) {
                this.e = false;
                n();
                this.b.t0.a = -1;
                this.f = null;
                this.a = -1;
                this.d = false;
                this.c.l1(this);
                this.c = null;
                this.b = null;
            }
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        O0 = false;
        P0 = i2 >= 23;
        Q0 = true;
        R0 = true;
        S0 = false;
        T0 = false;
        Class cls = Integer.TYPE;
        U0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        V0 = new c();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private void A1() {
        this.q0.f();
        p pVar = this.y;
        if (pVar != null) {
            pVar.Q1();
        }
    }

    private void B() {
        int i2 = this.L;
        this.L = 0;
        if (i2 == 0 || !w0()) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain();
        obtain.setEventType(2048);
        defpackage.c0.b(obtain, i2);
        sendAccessibilityEventUnchecked(obtain);
    }

    private void C0(int i2, int i3, MotionEvent motionEvent, int i4) {
        p pVar = this.y;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.J) {
            return;
        }
        int[] iArr = this.G0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean q2 = pVar.q();
        boolean r2 = this.y.r();
        w1(r2 ? (q2 ? 1 : 0) | 2 : q2 ? 1 : 0, i4);
        if (G(q2 ? i2 : 0, r2 ? i3 : 0, this.G0, this.E0, i4)) {
            int[] iArr2 = this.G0;
            i2 -= iArr2[0];
            i3 -= iArr2[1];
        }
        k1(q2 ? i2 : 0, r2 ? i3 : 0, motionEvent, i4);
        androidx.recyclerview.widget.h hVar = this.r0;
        if (hVar != null && (i2 != 0 || i3 != 0)) {
            hVar.f(this, i2, i3);
        }
        y1(i4);
    }

    private void D() {
        this.t0.a(1);
        R(this.t0);
        this.t0.j = false;
        v1();
        this.r.f();
        K0();
        S0();
        i1();
        a0 a0Var = this.t0;
        a0Var.i = a0Var.k && this.x0;
        this.x0 = false;
        this.w0 = false;
        a0Var.h = a0Var.l;
        a0Var.f = this.x.a();
        W(this.C0);
        if (this.t0.k) {
            int g2 = this.q.g();
            for (int i2 = 0; i2 < g2; i2++) {
                d0 i0 = i0(this.q.f(i2));
                if (!i0.L() && (!i0.v() || this.x.m())) {
                    this.r.e(i0, this.b0.u(this.t0, i0, m.e(i0), i0.q()));
                    if (this.t0.i && i0.A() && !i0.x() && !i0.L() && !i0.v()) {
                        this.r.c(e0(i0), i0);
                    }
                }
            }
        }
        if (this.t0.l) {
            j1();
            a0 a0Var2 = this.t0;
            boolean z2 = a0Var2.g;
            a0Var2.g = false;
            this.y.d1(this.n, a0Var2);
            this.t0.g = z2;
            for (int i3 = 0; i3 < this.q.g(); i3++) {
                d0 i02 = i0(this.q.f(i3));
                if (!i02.L() && !this.r.i(i02)) {
                    int e2 = m.e(i02);
                    boolean r2 = i02.r(8192);
                    if (!r2) {
                        e2 |= 4096;
                    }
                    m.c u2 = this.b0.u(this.t0, i02, e2, i02.q());
                    if (r2) {
                        V0(i02, u2);
                    } else {
                        this.r.a(i02, u2);
                    }
                }
            }
            t();
        } else {
            t();
        }
        L0();
        x1(false);
        this.t0.e = 2;
    }

    private void E() {
        v1();
        K0();
        this.t0.a(6);
        this.p.j();
        this.t0.f = this.x.a();
        this.t0.d = 0;
        if (this.o != null && this.x.f()) {
            Parcelable parcelable = this.o.o;
            if (parcelable != null) {
                this.y.i1(parcelable);
            }
            this.o = null;
        }
        a0 a0Var = this.t0;
        a0Var.h = false;
        this.y.d1(this.n, a0Var);
        a0 a0Var2 = this.t0;
        a0Var2.g = false;
        a0Var2.k = a0Var2.k && this.b0 != null;
        a0Var2.e = 4;
        L0();
        x1(false);
    }

    private void F() {
        RecyclerView recyclerView;
        this.t0.a(4);
        v1();
        K0();
        a0 a0Var = this.t0;
        a0Var.e = 1;
        if (a0Var.k) {
            for (int g2 = this.q.g() - 1; g2 >= 0; g2--) {
                d0 i0 = i0(this.q.f(g2));
                if (!i0.L()) {
                    long e0 = e0(i0);
                    m.c t2 = this.b0.t(this.t0, i0);
                    d0 g3 = this.r.g(e0);
                    if (g3 == null || g3.L()) {
                        this.r.d(i0, t2);
                    } else {
                        boolean h2 = this.r.h(g3);
                        boolean h3 = this.r.h(i0);
                        if (h2 && g3 == i0) {
                            this.r.d(i0, t2);
                        } else {
                            m.c n2 = this.r.n(g3);
                            this.r.d(i0, t2);
                            m.c m2 = this.r.m(i0);
                            if (n2 == null) {
                                o0(e0, i0, g3);
                            } else {
                                n(g3, i0, n2, m2, h2, h3);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.r.o(recyclerView.M0);
        } else {
            recyclerView = this;
        }
        recyclerView.y.r1(recyclerView.n);
        a0 a0Var2 = recyclerView.t0;
        a0Var2.c = a0Var2.f;
        recyclerView.P = false;
        recyclerView.Q = false;
        a0Var2.k = false;
        a0Var2.l = false;
        recyclerView.y.h = false;
        ArrayList arrayList = recyclerView.n.b;
        if (arrayList != null) {
            arrayList.clear();
        }
        p pVar = recyclerView.y;
        if (pVar.n) {
            pVar.m = 0;
            pVar.n = false;
            recyclerView.n.K();
        }
        recyclerView.y.e1(recyclerView.t0);
        L0();
        x1(false);
        recyclerView.r.f();
        int[] iArr = recyclerView.C0;
        if (y(iArr[0], iArr[1])) {
            J(0, 0);
        }
        W0();
        g1();
    }

    private boolean L(MotionEvent motionEvent) {
        s sVar = this.C;
        if (sVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return V(motionEvent);
        }
        sVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.C = null;
        }
        return true;
    }

    private void N0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.d0) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.d0 = motionEvent.getPointerId(i2);
            int x2 = (int) (motionEvent.getX(i2) + 0.5f);
            this.h0 = x2;
            this.f0 = x2;
            int y2 = (int) (motionEvent.getY(i2) + 0.5f);
            this.i0 = y2;
            this.g0 = y2;
        }
    }

    private boolean R0() {
        return this.b0 != null && this.y.R1();
    }

    private void S0() {
        boolean z2;
        if (this.P) {
            this.p.y();
            if (this.Q) {
                this.y.Y0(this);
            }
        }
        if (R0()) {
            this.p.w();
        } else {
            this.p.j();
        }
        boolean z3 = this.w0 || this.x0;
        this.t0.k = this.G && this.b0 != null && ((z2 = this.P) || z3 || this.y.h) && (!z2 || this.x.m());
        a0 a0Var = this.t0;
        a0Var.l = a0Var.k && z3 && !this.P && R0();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void U0(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L21
            r6.N()
            android.widget.EdgeEffect r3 = r6.U
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
            defpackage.wg0.c(r3, r4, r9)
        L1f:
            r9 = 1
            goto L3c
        L21:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L3b
            r6.O()
            android.widget.EdgeEffect r3 = r6.W
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            defpackage.wg0.c(r3, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L56
            r6.P()
            android.widget.EdgeEffect r9 = r6.V
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            defpackage.wg0.c(r9, r0, r7)
            goto L72
        L56:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L71
            r6.M()
            android.widget.EdgeEffect r9 = r6.a0
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            defpackage.wg0.c(r9, r3, r0)
            goto L72
        L71:
            r1 = r9
        L72:
            if (r1 != 0) goto L7e
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L7e
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L7d
            goto L7e
        L7d:
            return
        L7e:
            defpackage.ix2.h0(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.U0(float, float, float, float):void");
    }

    private boolean V(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.B.size();
        for (int i2 = 0; i2 < size; i2++) {
            s sVar = (s) this.B.get(i2);
            if (sVar.c(this, motionEvent) && action != 3) {
                this.C = sVar;
                return true;
            }
        }
        return false;
    }

    private void W(int[] iArr) {
        int g2 = this.q.g();
        if (g2 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < g2; i4++) {
            d0 i0 = i0(this.q.f(i4));
            if (!i0.L()) {
                int o2 = i0.o();
                if (o2 < i2) {
                    i2 = o2;
                }
                if (o2 > i3) {
                    i3 = o2;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    private void W0() {
        View findViewById;
        if (!this.p0 || this.x == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!T0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.q.n(focusedChild)) {
                    return;
                }
            } else if (this.q.g() == 0) {
                requestFocus();
                return;
            }
        }
        View view = null;
        d0 a02 = (this.t0.n == -1 || !this.x.m()) ? null : a0(this.t0.n);
        if (a02 != null && !this.q.n(a02.a) && a02.a.hasFocusable()) {
            view = a02.a;
        } else if (this.q.g() > 0) {
            view = Y();
        }
        if (view != null) {
            int i2 = this.t0.o;
            if (i2 != -1 && (findViewById = view.findViewById(i2)) != null && findViewById.isFocusable()) {
                view = findViewById;
            }
            view.requestFocus();
        }
    }

    static RecyclerView X(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView X = X(viewGroup.getChildAt(i2));
            if (X != null) {
                return X;
            }
        }
        return null;
    }

    private void X0() {
        boolean z2;
        EdgeEffect edgeEffect = this.U;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z2 = this.U.isFinished();
        } else {
            z2 = false;
        }
        EdgeEffect edgeEffect2 = this.V;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z2 |= this.V.isFinished();
        }
        EdgeEffect edgeEffect3 = this.W;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z2 |= this.W.isFinished();
        }
        EdgeEffect edgeEffect4 = this.a0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z2 |= this.a0.isFinished();
        }
        if (z2) {
            ix2.h0(this);
        }
    }

    private View Y() {
        d0 Z;
        a0 a0Var = this.t0;
        int i2 = a0Var.m;
        if (i2 == -1) {
            i2 = 0;
        }
        int b2 = a0Var.b();
        for (int i3 = i2; i3 < b2; i3++) {
            d0 Z2 = Z(i3);
            if (Z2 == null) {
                break;
            }
            if (Z2.a.hasFocusable()) {
                return Z2.a;
            }
        }
        int min = Math.min(b2, i2);
        do {
            min--;
            if (min < 0 || (Z = Z(min)) == null) {
                return null;
            }
        } while (!Z.a.hasFocusable());
        return Z.a;
    }

    private void f1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.u.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.c) {
                Rect rect = layoutParams2.b;
                Rect rect2 = this.u;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.u);
            offsetRectIntoDescendantCoords(view, this.u);
        }
        this.y.y1(this, view, this.u, !this.G, view2 == null);
    }

    private void g(d0 d0Var) {
        View view = d0Var.a;
        boolean z2 = view.getParent() == this;
        this.n.J(h0(view));
        if (d0Var.z()) {
            this.q.c(view, -1, view.getLayoutParams(), true);
        } else if (z2) {
            this.q.k(view);
        } else {
            this.q.b(view, true);
        }
    }

    private void g1() {
        a0 a0Var = this.t0;
        a0Var.n = -1L;
        a0Var.m = -1;
        a0Var.o = -1;
    }

    private km1 getScrollingChildHelper() {
        if (this.D0 == null) {
            this.D0 = new km1(this);
        }
        return this.D0;
    }

    private void h1() {
        VelocityTracker velocityTracker = this.e0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        y1(0);
        X0();
    }

    static d0 i0(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).a;
    }

    private void i1() {
        View focusedChild = (this.p0 && hasFocus() && this.x != null) ? getFocusedChild() : null;
        d0 U = focusedChild != null ? U(focusedChild) : null;
        if (U == null) {
            g1();
            return;
        }
        this.t0.n = this.x.m() ? U.m() : -1L;
        this.t0.m = this.P ? -1 : U.x() ? U.d : U.j();
        this.t0.o = l0(U.a);
    }

    static void k0(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    private int l0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private String m0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void n(d0 d0Var, d0 d0Var2, m.c cVar, m.c cVar2, boolean z2, boolean z3) {
        d0Var.I(false);
        if (z2) {
            g(d0Var);
        }
        if (d0Var != d0Var2) {
            if (z3) {
                g(d0Var2);
            }
            d0Var.h = d0Var2;
            g(d0Var);
            this.n.J(d0Var);
            d0Var2.I(false);
            d0Var2.i = d0Var;
        }
        if (this.b0.b(d0Var, d0Var2, cVar, cVar2)) {
            Q0();
        }
    }

    private void n1(h hVar, boolean z2, boolean z3) {
        h hVar2 = this.x;
        if (hVar2 != null) {
            hVar2.H(this.m);
            this.x.z(this);
        }
        if (!z2 || z3) {
            Y0();
        }
        this.p.y();
        h hVar3 = this.x;
        this.x = hVar;
        if (hVar != null) {
            hVar.E(this.m);
            hVar.v(this);
        }
        p pVar = this.y;
        if (pVar != null) {
            pVar.K0(hVar3, this.x);
        }
        this.n.x(hVar3, this.x, z2);
        this.t0.g = true;
    }

    private void o0(long j2, d0 d0Var, d0 d0Var2) {
        int g2 = this.q.g();
        for (int i2 = 0; i2 < g2; i2++) {
            d0 i0 = i0(this.q.f(i2));
            if (i0 != d0Var && e0(i0) == j2) {
                h hVar = this.x;
                if (hVar == null || !hVar.m()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + i0 + " \n View Holder 2:" + d0Var + Q());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + i0 + " \n View Holder 2:" + d0Var + Q());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + d0Var2 + " cannot be found but it is necessary for " + d0Var + Q());
    }

    private boolean q0() {
        int g2 = this.q.g();
        for (int i2 = 0; i2 < g2; i2++) {
            d0 i0 = i0(this.q.f(i2));
            if (i0 != null && !i0.L() && i0.A()) {
                return true;
            }
        }
        return false;
    }

    private void r() {
        h1();
        setScrollState(0);
    }

    static void s(d0 d0Var) {
        WeakReference weakReference = d0Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == d0Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            d0Var.b = null;
        }
    }

    private void s0() {
        if (ix2.B(this) == 0) {
            ix2.C0(this, 8);
        }
    }

    private void t0() {
        this.q = new androidx.recyclerview.widget.c(new e());
    }

    private void w(Context context, String str, AttributeSet attributeSet, int i2, int i3) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            String m0 = m0(context, trim);
            try {
                Class<? extends U> asSubclass = Class.forName(m0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(p.class);
                try {
                    constructor = asSubclass.getConstructor(U0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i2), Integer.valueOf(i3)};
                } catch (NoSuchMethodException e2) {
                    objArr = null;
                    try {
                        constructor = asSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e3) {
                        e3.initCause(e2);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + m0, e3);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((p) constructor.newInstance(objArr));
            } catch (ClassCastException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + m0, e4);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + m0, e5);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + m0, e6);
            } catch (InstantiationException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + m0, e7);
            } catch (InvocationTargetException e8) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + m0, e8);
            }
        }
    }

    private boolean y(int i2, int i3) {
        W(this.C0);
        int[] iArr = this.C0;
        return (iArr[0] == i2 && iArr[1] == i3) ? false : true;
    }

    private boolean y0(View view, View view2, int i2) {
        int i3;
        if (view2 == null || view2 == this || view2 == view || T(view2) == null) {
            return false;
        }
        if (view == null || T(view) == null) {
            return true;
        }
        this.u.set(0, 0, view.getWidth(), view.getHeight());
        this.v.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.u);
        offsetDescendantRectToMyCoords(view2, this.v);
        char c2 = 65535;
        int i4 = this.y.e0() == 1 ? -1 : 1;
        Rect rect = this.u;
        int i5 = rect.left;
        Rect rect2 = this.v;
        int i6 = rect2.left;
        if ((i5 < i6 || rect.right <= i6) && rect.right < rect2.right) {
            i3 = 1;
        } else {
            int i7 = rect.right;
            int i8 = rect2.right;
            i3 = ((i7 > i8 || i5 >= i8) && i5 > i6) ? -1 : 0;
        }
        int i9 = rect.top;
        int i10 = rect2.top;
        if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
            c2 = 1;
        } else {
            int i11 = rect.bottom;
            int i12 = rect2.bottom;
            if ((i11 <= i12 && i9 < i12) || i9 <= i10) {
                c2 = 0;
            }
        }
        if (i2 == 1) {
            return c2 < 0 || (c2 == 0 && i3 * i4 < 0);
        }
        if (i2 == 2) {
            return c2 > 0 || (c2 == 0 && i3 * i4 > 0);
        }
        if (i2 == 17) {
            return i3 < 0;
        }
        if (i2 == 33) {
            return c2 < 0;
        }
        if (i2 == 66) {
            return i3 > 0;
        }
        if (i2 == 130) {
            return c2 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i2 + Q());
    }

    void A(View view) {
        d0 i0 = i0(view);
        J0(view);
        h hVar = this.x;
        if (hVar != null && i0 != null) {
            hVar.C(i0);
        }
        List list = this.O;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((q) this.O.get(size)).b(view);
            }
        }
    }

    void A0() {
        int j2 = this.q.j();
        for (int i2 = 0; i2 < j2; i2++) {
            ((LayoutParams) this.q.i(i2).getLayoutParams()).c = true;
        }
        this.n.s();
    }

    void B0() {
        int j2 = this.q.j();
        for (int i2 = 0; i2 < j2; i2++) {
            d0 i0 = i0(this.q.i(i2));
            if (i0 != null && !i0.L()) {
                i0.b(6);
            }
        }
        A0();
        this.n.t();
    }

    void B1(int i2, int i3, Object obj) {
        int i4;
        int j2 = this.q.j();
        int i5 = i2 + i3;
        for (int i6 = 0; i6 < j2; i6++) {
            View i7 = this.q.i(i6);
            d0 i0 = i0(i7);
            if (i0 != null && !i0.L() && (i4 = i0.c) >= i2 && i4 < i5) {
                i0.b(2);
                i0.a(obj);
                ((LayoutParams) i7.getLayoutParams()).c = true;
            }
        }
        this.n.M(i2, i3);
    }

    void C() {
        if (this.x == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.y == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.t0.j = false;
        boolean z2 = this.J0 && !(this.K0 == getWidth() && this.L0 == getHeight());
        this.K0 = 0;
        this.L0 = 0;
        this.J0 = false;
        if (this.t0.e == 1) {
            D();
            this.y.F1(this);
            E();
        } else if (this.p.q() || z2 || this.y.t0() != getWidth() || this.y.c0() != getHeight()) {
            this.y.F1(this);
            E();
        } else {
            this.y.F1(this);
        }
        F();
    }

    public void D0(int i2) {
        int g2 = this.q.g();
        for (int i3 = 0; i3 < g2; i3++) {
            this.q.f(i3).offsetLeftAndRight(i2);
        }
    }

    public void E0(int i2) {
        int g2 = this.q.g();
        for (int i3 = 0; i3 < g2; i3++) {
            this.q.f(i3).offsetTopAndBottom(i2);
        }
    }

    void F0(int i2, int i3) {
        int j2 = this.q.j();
        for (int i4 = 0; i4 < j2; i4++) {
            d0 i0 = i0(this.q.i(i4));
            if (i0 != null && !i0.L() && i0.c >= i2) {
                i0.C(i3, false);
                this.t0.g = true;
            }
        }
        this.n.u(i2, i3);
        requestLayout();
    }

    public boolean G(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().d(i2, i3, iArr, iArr2, i4);
    }

    void G0(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int j2 = this.q.j();
        if (i2 < i3) {
            i6 = -1;
            i5 = i2;
            i4 = i3;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i8 = 0; i8 < j2; i8++) {
            d0 i0 = i0(this.q.i(i8));
            if (i0 != null && (i7 = i0.c) >= i5 && i7 <= i4) {
                if (i7 == i2) {
                    i0.C(i3 - i2, false);
                } else {
                    i0.C(i6, false);
                }
                this.t0.g = true;
            }
        }
        this.n.v(i2, i3);
        requestLayout();
    }

    public final void H(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().e(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    void H0(int i2, int i3, boolean z2) {
        int i4 = i2 + i3;
        int j2 = this.q.j();
        for (int i5 = 0; i5 < j2; i5++) {
            d0 i0 = i0(this.q.i(i5));
            if (i0 != null && !i0.L()) {
                int i6 = i0.c;
                if (i6 >= i4) {
                    i0.C(-i3, z2);
                    this.t0.g = true;
                } else if (i6 >= i2) {
                    i0.i(i2 - 1, -i3, z2);
                    this.t0.g = true;
                }
            }
        }
        this.n.w(i2, i3, z2);
        requestLayout();
    }

    void I(int i2) {
        p pVar = this.y;
        if (pVar != null) {
            pVar.k1(i2);
        }
        O0(i2);
        t tVar = this.u0;
        if (tVar != null) {
            tVar.a(this, i2);
        }
        List list = this.v0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((t) this.v0.get(size)).a(this, i2);
            }
        }
    }

    void J(int i2, int i3) {
        this.S++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        P0(i2, i3);
        t tVar = this.u0;
        if (tVar != null) {
            tVar.b(this, i2, i3);
        }
        List list = this.v0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((t) this.v0.get(size)).b(this, i2, i3);
            }
        }
        this.S--;
    }

    void K() {
        int i2;
        for (int size = this.H0.size() - 1; size >= 0; size--) {
            d0 d0Var = (d0) this.H0.get(size);
            if (d0Var.a.getParent() == this && !d0Var.L() && (i2 = d0Var.q) != -1) {
                ix2.A0(d0Var.a, i2);
                d0Var.q = -1;
            }
        }
        this.H0.clear();
    }

    void K0() {
        this.R++;
    }

    void L0() {
        M0(true);
    }

    void M() {
        if (this.a0 != null) {
            return;
        }
        EdgeEffect a2 = this.T.a(this, 3);
        this.a0 = a2;
        if (this.s) {
            a2.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a2.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void M0(boolean z2) {
        int i2 = this.R - 1;
        this.R = i2;
        if (i2 < 1) {
            this.R = 0;
            if (z2) {
                B();
                K();
            }
        }
    }

    void N() {
        if (this.U != null) {
            return;
        }
        EdgeEffect a2 = this.T.a(this, 0);
        this.U = a2;
        if (this.s) {
            a2.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a2.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void O() {
        if (this.W != null) {
            return;
        }
        EdgeEffect a2 = this.T.a(this, 2);
        this.W = a2;
        if (this.s) {
            a2.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a2.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void P() {
        if (this.V != null) {
            return;
        }
        EdgeEffect a2 = this.T.a(this, 1);
        this.V = a2;
        if (this.s) {
            a2.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a2.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    String Q() {
        return " " + super.toString() + ", adapter:" + this.x + ", layout:" + this.y + ", context:" + getContext();
    }

    void Q0() {
        if (this.z0 || !this.D) {
            return;
        }
        ix2.i0(this, this.I0);
        this.z0 = true;
    }

    final void R(a0 a0Var) {
        if (getScrollState() != 2) {
            a0Var.p = 0;
            a0Var.q = 0;
        } else {
            OverScroller overScroller = this.q0.o;
            a0Var.p = overScroller.getFinalX() - overScroller.getCurrX();
            a0Var.q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    public View S(float f2, float f3) {
        for (int g2 = this.q.g() - 1; g2 >= 0; g2--) {
            View f4 = this.q.f(g2);
            float translationX = f4.getTranslationX();
            float translationY = f4.getTranslationY();
            if (f2 >= f4.getLeft() + translationX && f2 <= f4.getRight() + translationX && f3 >= f4.getTop() + translationY && f3 <= f4.getBottom() + translationY) {
                return f4;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View T(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L4:
            if (r0 == 0) goto L14
            if (r0 == r2) goto L14
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L14
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L4
        L14:
            if (r0 != r2) goto L17
            return r3
        L17:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.T(android.view.View):android.view.View");
    }

    void T0(boolean z2) {
        this.Q = z2 | this.Q;
        this.P = true;
        B0();
    }

    public d0 U(View view) {
        View T = T(view);
        if (T == null) {
            return null;
        }
        return h0(T);
    }

    void V0(d0 d0Var, m.c cVar) {
        d0Var.H(0, 8192);
        if (this.t0.i && d0Var.A() && !d0Var.x() && !d0Var.L()) {
            this.r.c(e0(d0Var), d0Var);
        }
        this.r.e(d0Var, cVar);
    }

    void Y0() {
        m mVar = this.b0;
        if (mVar != null) {
            mVar.k();
        }
        p pVar = this.y;
        if (pVar != null) {
            pVar.q1(this.n);
            this.y.r1(this.n);
        }
        this.n.c();
    }

    public d0 Z(int i2) {
        d0 d0Var = null;
        if (this.P) {
            return null;
        }
        int j2 = this.q.j();
        for (int i3 = 0; i3 < j2; i3++) {
            d0 i0 = i0(this.q.i(i3));
            if (i0 != null && !i0.x() && d0(i0) == i2) {
                if (!this.q.n(i0.a)) {
                    return i0;
                }
                d0Var = i0;
            }
        }
        return d0Var;
    }

    boolean Z0(View view) {
        v1();
        boolean r2 = this.q.r(view);
        if (r2) {
            d0 i0 = i0(view);
            this.n.J(i0);
            this.n.C(i0);
        }
        x1(!r2);
        return r2;
    }

    void a(int i2, int i3) {
        if (i2 < 0) {
            N();
            if (this.U.isFinished()) {
                this.U.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            O();
            if (this.W.isFinished()) {
                this.W.onAbsorb(i2);
            }
        }
        if (i3 < 0) {
            P();
            if (this.V.isFinished()) {
                this.V.onAbsorb(-i3);
            }
        } else if (i3 > 0) {
            M();
            if (this.a0.isFinished()) {
                this.a0.onAbsorb(i3);
            }
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        ix2.h0(this);
    }

    public d0 a0(long j2) {
        h hVar = this.x;
        d0 d0Var = null;
        if (hVar != null && hVar.m()) {
            int j3 = this.q.j();
            for (int i2 = 0; i2 < j3; i2++) {
                d0 i0 = i0(this.q.i(i2));
                if (i0 != null && !i0.x() && i0.m() == j2) {
                    if (!this.q.n(i0.a)) {
                        return i0;
                    }
                    d0Var = i0;
                }
            }
        }
        return d0Var;
    }

    public void a1(o oVar) {
        p pVar = this.y;
        if (pVar != null) {
            pVar.m("Cannot remove item decoration during a scroll  or layout");
        }
        this.A.remove(oVar);
        if (this.A.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        A0();
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i2, int i3) {
        p pVar = this.y;
        if (pVar == null || !pVar.L0(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.recyclerview.widget.RecyclerView.d0 b0(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.c r0 = r5.q
            int r0 = r0.j()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.c r3 = r5.q
            android.view.View r3 = r3.i(r2)
            androidx.recyclerview.widget.RecyclerView$d0 r3 = i0(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.x()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.c
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.o()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.c r1 = r5.q
            android.view.View r4 = r3.a
            boolean r1 = r1.n(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.b0(int, boolean):androidx.recyclerview.widget.RecyclerView$d0");
    }

    public void b1(q qVar) {
        List list = this.O;
        if (list == null) {
            return;
        }
        list.remove(qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean c0(int i2, int i3) {
        p pVar = this.y;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.J) {
            return false;
        }
        int q2 = pVar.q();
        boolean r2 = this.y.r();
        if (q2 == 0 || Math.abs(i2) < this.l0) {
            i2 = 0;
        }
        if (!r2 || Math.abs(i3) < this.l0) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        float f2 = i2;
        float f3 = i3;
        if (!dispatchNestedPreFling(f2, f3)) {
            boolean z2 = q2 != 0 || r2;
            dispatchNestedFling(f2, f3, z2);
            r rVar = this.k0;
            if (rVar != null && rVar.a(i2, i3)) {
                return true;
            }
            if (z2) {
                if (r2) {
                    q2 = (q2 == true ? 1 : 0) | 2;
                }
                w1(q2, 1);
                int i4 = this.m0;
                int max = Math.max(-i4, Math.min(i2, i4));
                int i5 = this.m0;
                this.q0.b(max, Math.max(-i5, Math.min(i3, i5)));
                return true;
            }
        }
        return false;
    }

    public void c1(s sVar) {
        this.B.remove(sVar);
        if (this.C == sVar) {
            this.C = null;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.y.s((LayoutParams) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        p pVar = this.y;
        if (pVar != null && pVar.q()) {
            return this.y.w(this.t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        p pVar = this.y;
        if (pVar != null && pVar.q()) {
            return this.y.x(this.t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        p pVar = this.y;
        if (pVar != null && pVar.q()) {
            return this.y.y(this.t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        p pVar = this.y;
        if (pVar != null && pVar.r()) {
            return this.y.z(this.t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        p pVar = this.y;
        if (pVar != null && pVar.r()) {
            return this.y.A(this.t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        p pVar = this.y;
        if (pVar != null && pVar.r()) {
            return this.y.B(this.t0);
        }
        return 0;
    }

    int d0(d0 d0Var) {
        if (d0Var.r(524) || !d0Var.u()) {
            return -1;
        }
        return this.p.e(d0Var.c);
    }

    public void d1(t tVar) {
        List list = this.v0;
        if (list != null) {
            list.remove(tVar);
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return getScrollingChildHelper().a(f2, f3, z2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i2, i3, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().f(i2, i3, i4, i5, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z2;
        super.draw(canvas);
        int size = this.A.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ((o) this.A.get(i2)).k(canvas, this, this.t0);
        }
        EdgeEffect edgeEffect = this.U;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.s ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.U;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.V;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.s) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.V;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.W;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.s ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.W;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.a0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.s) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.a0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(save4);
        }
        if ((z2 || this.b0 == null || this.A.size() <= 0 || !this.b0.p()) ? z2 : true) {
            ix2.h0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    long e0(d0 d0Var) {
        return this.x.m() ? d0Var.m() : d0Var.c;
    }

    void e1() {
        d0 d0Var;
        int g2 = this.q.g();
        for (int i2 = 0; i2 < g2; i2++) {
            View f2 = this.q.f(i2);
            d0 h0 = h0(f2);
            if (h0 != null && (d0Var = h0.i) != null) {
                View view = d0Var.a;
                int left = f2.getLeft();
                int top = f2.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    public int f0(View view) {
        d0 i0 = i0(view);
        if (i0 != null) {
            return i0.j();
        }
        return -1;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i2) {
        View view2;
        boolean z2;
        View W0 = this.y.W0(view, i2);
        if (W0 != null) {
            return W0;
        }
        boolean z3 = (this.x == null || this.y == null || x0() || this.J) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z3 && (i2 == 2 || i2 == 1)) {
            if (this.y.r()) {
                int i3 = i2 == 2 ? 130 : 33;
                z2 = focusFinder.findNextFocus(this, view, i3) == null;
                if (S0) {
                    i2 = i3;
                }
            } else {
                z2 = false;
            }
            if (!z2 && this.y.q()) {
                int i4 = (this.y.e0() == 1) ^ (i2 == 2) ? 66 : 17;
                boolean z4 = focusFinder.findNextFocus(this, view, i4) == null;
                if (S0) {
                    i2 = i4;
                }
                z2 = z4;
            }
            if (z2) {
                v();
                if (T(view) == null) {
                    return null;
                }
                v1();
                this.y.P0(view, i2, this.n, this.t0);
                x1(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i2);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i2);
            if (findNextFocus == null && z3) {
                v();
                if (T(view) == null) {
                    return null;
                }
                v1();
                view2 = this.y.P0(view, i2, this.n, this.t0);
                x1(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 == null || view2.hasFocusable()) {
            return y0(view, view2, i2) ? view2 : super.focusSearch(view, i2);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i2);
        }
        f1(view2, null);
        return view;
    }

    public int g0(View view) {
        d0 i0 = i0(view);
        if (i0 != null) {
            return i0.o();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        p pVar = this.y;
        if (pVar != null) {
            return pVar.J();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Q());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        p pVar = this.y;
        if (pVar != null) {
            return pVar.K(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Q());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public h getAdapter() {
        return this.x;
    }

    @Override // android.view.View
    public int getBaseline() {
        p pVar = this.y;
        return pVar != null ? pVar.M() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        k kVar = this.B0;
        return kVar == null ? super.getChildDrawingOrder(i2, i3) : kVar.a(i2, i3);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.s;
    }

    public androidx.recyclerview.widget.p getCompatAccessibilityDelegate() {
        return this.A0;
    }

    public l getEdgeEffectFactory() {
        return this.T;
    }

    public m getItemAnimator() {
        return this.b0;
    }

    public int getItemDecorationCount() {
        return this.A.size();
    }

    public p getLayoutManager() {
        return this.y;
    }

    public int getMaxFlingVelocity() {
        return this.m0;
    }

    public int getMinFlingVelocity() {
        return this.l0;
    }

    long getNanoTime() {
        if (R0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public r getOnFlingListener() {
        return this.k0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.p0;
    }

    public u getRecycledViewPool() {
        return this.n.i();
    }

    public int getScrollState() {
        return this.c0;
    }

    public void h(o oVar) {
        i(oVar, -1);
    }

    public d0 h0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return i0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(o oVar, int i2) {
        p pVar = this.y;
        if (pVar != null) {
            pVar.m("Cannot add item decoration during a scroll  or layout");
        }
        if (this.A.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i2 < 0) {
            this.A.add(oVar);
        } else {
            this.A.add(i2, oVar);
        }
        A0();
        requestLayout();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.D;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.J;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(q qVar) {
        if (this.O == null) {
            this.O = new ArrayList();
        }
        this.O.add(qVar);
    }

    public void j0(View view, Rect rect) {
        k0(view, rect);
    }

    void j1() {
        int j2 = this.q.j();
        for (int i2 = 0; i2 < j2; i2++) {
            d0 i0 = i0(this.q.i(i2));
            if (!i0.L()) {
                i0.G();
            }
        }
    }

    public void k(s sVar) {
        this.B.add(sVar);
    }

    boolean k1(int i2, int i3, MotionEvent motionEvent, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        v();
        if (this.x != null) {
            int[] iArr = this.G0;
            iArr[0] = 0;
            iArr[1] = 0;
            l1(i2, i3, iArr);
            int[] iArr2 = this.G0;
            int i9 = iArr2[0];
            int i10 = iArr2[1];
            i7 = i2 - i9;
            i8 = i3 - i10;
            i6 = i10;
            i5 = i9;
        } else {
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        }
        if (!this.A.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.G0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        H(i5, i6, i7, i8, this.E0, i4, iArr3);
        int[] iArr4 = this.G0;
        int i11 = iArr4[0];
        int i12 = i7 - i11;
        int i13 = iArr4[1];
        int i14 = i8 - i13;
        boolean z2 = (i11 == 0 && i13 == 0) ? false : true;
        int i15 = this.h0;
        int[] iArr5 = this.E0;
        int i16 = iArr5[0];
        this.h0 = i15 - i16;
        int i17 = this.i0;
        int i18 = iArr5[1];
        this.i0 = i17 - i18;
        int[] iArr6 = this.F0;
        iArr6[0] = iArr6[0] + i16;
        iArr6[1] = iArr6[1] + i18;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !mg1.a(motionEvent, 8194)) {
                U0(motionEvent.getX(), i12, motionEvent.getY(), i14);
            }
            u(i2, i3);
        }
        if (i5 != 0 || i6 != 0) {
            J(i5, i6);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z2 && i5 == 0 && i6 == 0) ? false : true;
    }

    public void l(t tVar) {
        if (this.v0 == null) {
            this.v0 = new ArrayList();
        }
        this.v0.add(tVar);
    }

    void l1(int i2, int i3, int[] iArr) {
        v1();
        K0();
        xq2.a("RV Scroll");
        R(this.t0);
        int C1 = i2 != 0 ? this.y.C1(i2, this.n, this.t0) : 0;
        int E1 = i3 != 0 ? this.y.E1(i3, this.n, this.t0) : 0;
        xq2.b();
        e1();
        L0();
        x1(false);
        if (iArr != null) {
            iArr[0] = C1;
            iArr[1] = E1;
        }
    }

    void m(d0 d0Var, m.c cVar, m.c cVar2) {
        d0Var.I(false);
        if (this.b0.a(d0Var, cVar, cVar2)) {
            Q0();
        }
    }

    public void m1(int i2) {
        if (this.J) {
            return;
        }
        z1();
        p pVar = this.y;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.D1(i2);
            awakenScrollBars();
        }
    }

    Rect n0(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.c) {
            return layoutParams.b;
        }
        if (this.t0.e() && (layoutParams.b() || layoutParams.d())) {
            return layoutParams.b;
        }
        Rect rect = layoutParams.b;
        rect.set(0, 0, 0, 0);
        int size = this.A.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.u.set(0, 0, 0, 0);
            ((o) this.A.get(i2)).g(this.u, view, this, this.t0);
            int i3 = rect.left;
            Rect rect2 = this.u;
            rect.left = i3 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.c = false;
        return rect;
    }

    void o(d0 d0Var, m.c cVar, m.c cVar2) {
        g(d0Var);
        d0Var.I(false);
        if (this.b0.c(d0Var, cVar, cVar2)) {
            Q0();
        }
    }

    boolean o1(d0 d0Var, int i2) {
        if (!x0()) {
            ix2.A0(d0Var.a, i2);
            return true;
        }
        d0Var.q = i2;
        this.H0.add(d0Var);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.R = r0
            r1 = 1
            r5.D = r1
            boolean r2 = r5.G
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            r5.G = r1
            androidx.recyclerview.widget.RecyclerView$p r1 = r5.y
            if (r1 == 0) goto L1e
            r1.F(r5)
        L1e:
            r5.z0 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.R0
            if (r0 == 0) goto L61
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.h.q
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.h r1 = (androidx.recyclerview.widget.h) r1
            r5.r0 = r1
            if (r1 != 0) goto L5c
            androidx.recyclerview.widget.h r1 = new androidx.recyclerview.widget.h
            r1.<init>()
            r5.r0 = r1
            android.view.Display r1 = defpackage.ix2.v(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L4e
            if (r1 == 0) goto L4e
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L4e
            goto L50
        L4e:
            r1 = 1114636288(0x42700000, float:60.0)
        L50:
            androidx.recyclerview.widget.h r2 = r5.r0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.o = r3
            r0.set(r2)
        L5c:
            androidx.recyclerview.widget.h r0 = r5.r0
            r0.a(r5)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.h hVar;
        super.onDetachedFromWindow();
        m mVar = this.b0;
        if (mVar != null) {
            mVar.k();
        }
        z1();
        this.D = false;
        p pVar = this.y;
        if (pVar != null) {
            pVar.G(this, this.n);
        }
        this.H0.clear();
        removeCallbacks(this.I0);
        this.r.j();
        if (!R0 || (hVar = this.r0) == null) {
            return;
        }
        hVar.j(this);
        this.r0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.A.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((o) this.A.get(i2)).i(canvas, this, this.t0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$p r0 = r5.y
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.J
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L7a
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            androidx.recyclerview.widget.RecyclerView$p r0 = r5.y
            boolean r0 = r0.r()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.recyclerview.widget.RecyclerView$p r3 = r5.y
            boolean r3 = r3.q()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L64
        L3c:
            r3 = 0
            goto L64
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L62
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$p r3 = r5.y
            boolean r3 = r3.r()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            androidx.recyclerview.widget.RecyclerView$p r3 = r5.y
            boolean r3 = r3.q()
            if (r3 == 0) goto L62
            r3 = r0
            r0 = 0
            goto L64
        L62:
            r0 = 0
            goto L3c
        L64:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L7a
        L6c:
            float r2 = r5.n0
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.o0
            float r0 = r0 * r3
            int r0 = (int) r0
            r3 = 1
            r5.C0(r2, r0, r6, r3)
        L7a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (this.J) {
            return false;
        }
        this.C = null;
        if (V(motionEvent)) {
            r();
            return true;
        }
        p pVar = this.y;
        if (pVar == null) {
            return false;
        }
        boolean q2 = pVar.q();
        boolean r2 = this.y.r();
        if (this.e0 == null) {
            this.e0 = VelocityTracker.obtain();
        }
        this.e0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.K) {
                this.K = false;
            }
            this.d0 = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.h0 = x2;
            this.f0 = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.i0 = y2;
            this.g0 = y2;
            if (this.c0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                y1(1);
            }
            int[] iArr = this.F0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i2 = q2;
            if (r2) {
                i2 = (q2 ? 1 : 0) | 2;
            }
            w1(i2, 0);
        } else if (actionMasked == 1) {
            this.e0.clear();
            y1(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.d0);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.d0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x3 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.c0 != 1) {
                int i3 = x3 - this.f0;
                int i4 = y3 - this.g0;
                if (q2 == 0 || Math.abs(i3) <= this.j0) {
                    z2 = false;
                } else {
                    this.h0 = x3;
                    z2 = true;
                }
                if (r2 && Math.abs(i4) > this.j0) {
                    this.i0 = y3;
                    z2 = true;
                }
                if (z2) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            r();
        } else if (actionMasked == 5) {
            this.d0 = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.h0 = x4;
            this.f0 = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.i0 = y4;
            this.g0 = y4;
        } else if (actionMasked == 6) {
            N0(motionEvent);
        }
        return this.c0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        xq2.a("RV OnLayout");
        C();
        xq2.b();
        this.G = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        p pVar = this.y;
        if (pVar == null) {
            x(i2, i3);
            return;
        }
        boolean z2 = false;
        if (pVar.x0()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.y.f1(this.n, this.t0, i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z2 = true;
            }
            this.J0 = z2;
            if (z2 || this.x == null) {
                return;
            }
            if (this.t0.e == 1) {
                D();
            }
            this.y.G1(i2, i3);
            this.t0.j = true;
            E();
            this.y.J1(i2, i3);
            if (this.y.M1()) {
                this.y.G1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.t0.j = true;
                E();
                this.y.J1(i2, i3);
            }
            this.K0 = getMeasuredWidth();
            this.L0 = getMeasuredHeight();
            return;
        }
        if (this.E) {
            this.y.f1(this.n, this.t0, i2, i3);
            return;
        }
        if (this.M) {
            v1();
            K0();
            S0();
            L0();
            a0 a0Var = this.t0;
            if (a0Var.l) {
                a0Var.h = true;
            } else {
                this.p.j();
                this.t0.h = false;
            }
            this.M = false;
            x1(false);
        } else if (this.t0.l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        h hVar = this.x;
        if (hVar != null) {
            this.t0.f = hVar.a();
        } else {
            this.t0.f = 0;
        }
        v1();
        this.y.f1(this.n, this.t0, i2, i3);
        x1(false);
        this.t0.h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (x0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.o = savedState;
        super.onRestoreInstanceState(savedState.a());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.o;
        if (savedState2 != null) {
            savedState.b(savedState2);
            return savedState;
        }
        p pVar = this.y;
        if (pVar != null) {
            savedState.o = pVar.j1();
            return savedState;
        }
        savedState.o = null;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    void p(String str) {
        if (x0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + Q());
        }
        if (this.S > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + Q()));
        }
    }

    public boolean p0() {
        return !this.G || this.P || this.p.p();
    }

    boolean p1(AccessibilityEvent accessibilityEvent) {
        if (!x0()) {
            return false;
        }
        int a2 = accessibilityEvent != null ? defpackage.c0.a(accessibilityEvent) : 0;
        this.L |= a2 != 0 ? a2 : 0;
        return true;
    }

    boolean q(d0 d0Var) {
        m mVar = this.b0;
        return mVar == null || mVar.g(d0Var, d0Var.q());
    }

    public void q1(int i2, int i3) {
        r1(i2, i3, null);
    }

    void r0() {
        this.p = new androidx.recyclerview.widget.a(new f());
    }

    public void r1(int i2, int i3, Interpolator interpolator) {
        s1(i2, i3, interpolator, Integer.MIN_VALUE);
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z2) {
        d0 i0 = i0(view);
        if (i0 != null) {
            if (i0.z()) {
                i0.f();
            } else if (!i0.L()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + i0 + Q());
            }
        }
        view.clearAnimation();
        A(view);
        super.removeDetachedView(view, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.y.h1(this, this.t0, view, view2) && view2 != null) {
            f1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.y.x1(this, view, rect, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        int size = this.B.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((s) this.B.get(i2)).e(z2);
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.H != 0 || this.J) {
            this.I = true;
        } else {
            super.requestLayout();
        }
    }

    public void s1(int i2, int i3, Interpolator interpolator, int i4) {
        t1(i2, i3, interpolator, i4, false);
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        p pVar = this.y;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.J) {
            return;
        }
        boolean q2 = pVar.q();
        boolean r2 = this.y.r();
        if (q2 || r2) {
            if (!q2) {
                i2 = 0;
            }
            if (!r2) {
                i3 = 0;
            }
            k1(i2, i3, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (p1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.p pVar) {
        this.A0 = pVar;
        ix2.q0(this, pVar);
    }

    public void setAdapter(h hVar) {
        setLayoutFrozen(false);
        n1(hVar, false, true);
        T0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(k kVar) {
        if (kVar == this.B0) {
            return;
        }
        this.B0 = kVar;
        setChildrenDrawingOrderEnabled(kVar != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z2) {
        if (z2 != this.s) {
            v0();
        }
        this.s = z2;
        super.setClipToPadding(z2);
        if (this.G) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(l lVar) {
        ow1.g(lVar);
        this.T = lVar;
        v0();
    }

    public void setHasFixedSize(boolean z2) {
        this.E = z2;
    }

    public void setItemAnimator(m mVar) {
        m mVar2 = this.b0;
        if (mVar2 != null) {
            mVar2.k();
            this.b0.w(null);
        }
        this.b0 = mVar;
        if (mVar != null) {
            mVar.w(this.y0);
        }
    }

    public void setItemViewCacheSize(int i2) {
        this.n.G(i2);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(p pVar) {
        if (pVar == this.y) {
            return;
        }
        z1();
        if (this.y != null) {
            m mVar = this.b0;
            if (mVar != null) {
                mVar.k();
            }
            this.y.q1(this.n);
            this.y.r1(this.n);
            this.n.c();
            if (this.D) {
                this.y.G(this, this.n);
            }
            this.y.K1(null);
            this.y = null;
        } else {
            this.n.c();
        }
        this.q.o();
        this.y = pVar;
        if (pVar != null) {
            if (pVar.b != null) {
                throw new IllegalArgumentException("LayoutManager " + pVar + " is already attached to a RecyclerView:" + pVar.b.Q());
            }
            pVar.K1(this);
            if (this.D) {
                this.y.F(this);
            }
        }
        this.n.K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        getScrollingChildHelper().m(z2);
    }

    public void setOnFlingListener(r rVar) {
        this.k0 = rVar;
    }

    @Deprecated
    public void setOnScrollListener(t tVar) {
        this.u0 = tVar;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.p0 = z2;
    }

    public void setRecycledViewPool(u uVar) {
        this.n.E(uVar);
    }

    void setScrollState(int i2) {
        if (i2 == this.c0) {
            return;
        }
        this.c0 = i2;
        if (i2 != 2) {
            A1();
        }
        I(i2);
    }

    public void setScrollingTouchSlop(int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 != 0) {
            if (i2 == 1) {
                this.j0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
        }
        this.j0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(b0 b0Var) {
        this.n.F(b0Var);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().o(i2);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z2) {
        if (z2 != this.J) {
            p("Do not suppressLayout in layout or scroll");
            if (z2) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.J = true;
                this.K = true;
                z1();
                return;
            }
            this.J = false;
            if (this.I && this.y != null && this.x != null) {
                requestLayout();
            }
            this.I = false;
        }
    }

    void t() {
        int j2 = this.q.j();
        for (int i2 = 0; i2 < j2; i2++) {
            d0 i0 = i0(this.q.i(i2));
            if (!i0.L()) {
                i0.c();
            }
        }
        this.n.d();
    }

    void t1(int i2, int i3, Interpolator interpolator, int i4, boolean z2) {
        p pVar = this.y;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.J) {
            return;
        }
        if (!pVar.q()) {
            i2 = 0;
        }
        if (!this.y.r()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        if (i4 != Integer.MIN_VALUE && i4 <= 0) {
            scrollBy(i2, i3);
            return;
        }
        if (z2) {
            int i5 = i2 != 0 ? 1 : 0;
            if (i3 != 0) {
                i5 |= 2;
            }
            w1(i5, 1);
        }
        this.q0.e(i2, i3, i4, interpolator);
    }

    void u(int i2, int i3) {
        boolean z2;
        EdgeEffect edgeEffect = this.U;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            z2 = false;
        } else {
            this.U.onRelease();
            z2 = this.U.isFinished();
        }
        EdgeEffect edgeEffect2 = this.W;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.W.onRelease();
            z2 |= this.W.isFinished();
        }
        EdgeEffect edgeEffect3 = this.V;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.V.onRelease();
            z2 |= this.V.isFinished();
        }
        EdgeEffect edgeEffect4 = this.a0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.a0.onRelease();
            z2 |= this.a0.isFinished();
        }
        if (z2) {
            ix2.h0(this);
        }
    }

    void u0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.g(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(n02.a), resources.getDimensionPixelSize(n02.c), resources.getDimensionPixelOffset(n02.b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + Q());
        }
    }

    public void u1(int i2) {
        if (this.J) {
            return;
        }
        p pVar = this.y;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.O1(this, this.t0, i2);
        }
    }

    void v() {
        if (!this.G || this.P) {
            xq2.a("RV FullInvalidate");
            C();
            xq2.b();
            return;
        }
        if (this.p.p()) {
            if (!this.p.o(4) || this.p.o(11)) {
                if (this.p.p()) {
                    xq2.a("RV FullInvalidate");
                    C();
                    xq2.b();
                    return;
                }
                return;
            }
            xq2.a("RV PartialInvalidate");
            v1();
            K0();
            this.p.w();
            if (!this.I) {
                if (q0()) {
                    C();
                } else {
                    this.p.i();
                }
            }
            x1(true);
            L0();
            xq2.b();
        }
    }

    void v0() {
        this.a0 = null;
        this.V = null;
        this.W = null;
        this.U = null;
    }

    void v1() {
        int i2 = this.H + 1;
        this.H = i2;
        if (i2 != 1 || this.J) {
            return;
        }
        this.I = false;
    }

    boolean w0() {
        AccessibilityManager accessibilityManager = this.N;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean w1(int i2, int i3) {
        return getScrollingChildHelper().p(i2, i3);
    }

    void x(int i2, int i3) {
        setMeasuredDimension(p.t(i2, getPaddingLeft() + getPaddingRight(), ix2.E(this)), p.t(i3, getPaddingTop() + getPaddingBottom(), ix2.D(this)));
    }

    public boolean x0() {
        return this.R > 0;
    }

    void x1(boolean z2) {
        if (this.H < 1) {
            this.H = 1;
        }
        if (!z2 && !this.J) {
            this.I = false;
        }
        if (this.H == 1) {
            if (z2 && this.I && !this.J && this.y != null && this.x != null) {
                C();
            }
            if (!this.J) {
                this.I = false;
            }
        }
        this.H--;
    }

    public void y1(int i2) {
        getScrollingChildHelper().r(i2);
    }

    void z(View view) {
        d0 i0 = i0(view);
        I0(view);
        h hVar = this.x;
        if (hVar != null && i0 != null) {
            hVar.B(i0);
        }
        List list = this.O;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((q) this.O.get(size)).d(view);
            }
        }
    }

    void z0(int i2) {
        if (this.y == null) {
            return;
        }
        setScrollState(2);
        this.y.D1(i2);
        awakenScrollBars();
    }

    public void z1() {
        setScrollState(0);
        A1();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b02.a);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        Parcelable o;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o = parcel.readParcelable(classLoader == null ? p.class.getClassLoader() : classLoader);
        }

        void b(SavedState savedState) {
            this.o = savedState.o;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.o, 0);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.m = new x();
        this.n = new v();
        this.r = new androidx.recyclerview.widget.u();
        this.t = new a();
        this.u = new Rect();
        this.v = new Rect();
        this.w = new RectF();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.H = 0;
        this.P = false;
        this.Q = false;
        this.R = 0;
        this.S = 0;
        this.T = new l();
        this.b0 = new androidx.recyclerview.widget.d();
        this.c0 = 0;
        this.d0 = -1;
        this.n0 = Float.MIN_VALUE;
        this.o0 = Float.MIN_VALUE;
        this.p0 = true;
        this.q0 = new c0();
        this.s0 = R0 ? new h.b() : null;
        this.t0 = new a0();
        this.w0 = false;
        this.x0 = false;
        this.y0 = new n();
        this.z0 = false;
        this.C0 = new int[2];
        this.E0 = new int[2];
        this.F0 = new int[2];
        this.G0 = new int[2];
        this.H0 = new ArrayList();
        this.I0 = new b();
        this.K0 = 0;
        this.L0 = 0;
        this.M0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.j0 = viewConfiguration.getScaledTouchSlop();
        this.n0 = px2.f(viewConfiguration, context);
        this.o0 = px2.j(viewConfiguration, context);
        this.l0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.m0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.b0.w(this.y0);
        r0();
        t0();
        s0();
        if (ix2.A(this) == 0) {
            ix2.A0(this, 1);
        }
        this.N = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.p(this));
        int[] iArr = f22.f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i2, 0);
        ix2.o0(this, context, iArr, attributeSet, obtainStyledAttributes, i2, 0);
        String string = obtainStyledAttributes.getString(f22.o);
        if (obtainStyledAttributes.getInt(f22.i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.s = obtainStyledAttributes.getBoolean(f22.h, true);
        boolean z2 = obtainStyledAttributes.getBoolean(f22.j, false);
        this.F = z2;
        if (z2) {
            u0((StateListDrawable) obtainStyledAttributes.getDrawable(f22.m), obtainStyledAttributes.getDrawable(f22.n), (StateListDrawable) obtainStyledAttributes.getDrawable(f22.k), obtainStyledAttributes.getDrawable(f22.l));
        }
        obtainStyledAttributes.recycle();
        w(context, string, attributeSet, i2, 0);
        int[] iArr2 = N0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i2, 0);
        ix2.o0(this, context, iArr2, attributeSet, obtainStyledAttributes2, i2, 0);
        boolean z3 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z3);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        d0 a;
        final Rect b;
        boolean c;
        boolean d;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public int a() {
            return this.a.o();
        }

        public boolean b() {
            return this.a.A();
        }

        public boolean c() {
            return this.a.x();
        }

        public boolean d() {
            return this.a.v();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        p pVar = this.y;
        if (pVar != null) {
            return pVar.L(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Q());
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class j {
        public void c(int i, int i2, Object obj) {
            b(i, i2);
        }

        public void a() {
        }

        public void g() {
        }

        public void b(int i, int i2) {
        }

        public void d(int i, int i2) {
        }

        public void f(int i, int i2) {
        }

        public void e(int i, int i2, int i3) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class h {
        private final i a = new i();
        private boolean b = false;
        private a c = a.ALLOW;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public boolean A(d0 d0Var) {
            return false;
        }

        public void E(j jVar) {
            this.a.registerObserver(jVar);
        }

        public void F(boolean z) {
            if (l()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.b = z;
        }

        public void G(a aVar) {
            this.c = aVar;
            this.a.h();
        }

        public void H(j jVar) {
            this.a.unregisterObserver(jVar);
        }

        public abstract int a();

        public final void e(d0 d0Var, int i) {
            boolean z = d0Var.s == null;
            if (z) {
                d0Var.c = i;
                if (m()) {
                    d0Var.e = i(i);
                }
                d0Var.H(1, 519);
                xq2.a("RV OnBindView");
            }
            d0Var.s = this;
            x(d0Var, i, d0Var.q());
            if (z) {
                d0Var.d();
                ViewGroup.LayoutParams layoutParams = d0Var.a.getLayoutParams();
                if (layoutParams instanceof LayoutParams) {
                    ((LayoutParams) layoutParams).c = true;
                }
                xq2.b();
            }
        }

        boolean f() {
            int i = g.a[this.c.ordinal()];
            return i != 1 && (i != 2 || a() > 0);
        }

        public final d0 g(ViewGroup viewGroup, int i) {
            try {
                xq2.a("RV CreateView");
                d0 y = y(viewGroup, i);
                if (y.a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                y.f = i;
                return y;
            } finally {
                xq2.b();
            }
        }

        public int h(h hVar, d0 d0Var, int i) {
            if (hVar == this) {
                return i;
            }
            return -1;
        }

        public long i(int i) {
            return -1L;
        }

        public int j(int i) {
            return 0;
        }

        public final a k() {
            return this.c;
        }

        public final boolean l() {
            return this.a.a();
        }

        public final boolean m() {
            return this.b;
        }

        public final void n() {
            this.a.b();
        }

        public final void o(int i) {
            this.a.d(i, 1);
        }

        public final void p(int i, Object obj) {
            this.a.e(i, 1, obj);
        }

        public final void q(int i, int i2) {
            this.a.c(i, i2);
        }

        public final void r(int i, int i2) {
            this.a.d(i, i2);
        }

        public final void s(int i, int i2, Object obj) {
            this.a.e(i, i2, obj);
        }

        public final void t(int i, int i2) {
            this.a.f(i, i2);
        }

        public final void u(int i, int i2) {
            this.a.g(i, i2);
        }

        public abstract void w(d0 d0Var, int i);

        public void x(d0 d0Var, int i, List list) {
            w(d0Var, i);
        }

        public abstract d0 y(ViewGroup viewGroup, int i);

        public void B(d0 d0Var) {
        }

        public void C(d0 d0Var) {
        }

        public void D(d0 d0Var) {
        }

        public void v(RecyclerView recyclerView) {
        }

        public void z(RecyclerView recyclerView) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class m {
        private b a = null;
        private ArrayList b = new ArrayList();
        private long c = 120;
        private long d = 120;
        private long e = 250;
        private long f = 250;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public interface a {
            void a();
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        interface b {
            void a(d0 d0Var);
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static class c {
            public int a;
            public int b;
            public int c;
            public int d;

            public c a(d0 d0Var) {
                return b(d0Var, 0);
            }

            public c b(d0 d0Var, int i) {
                View view = d0Var.a;
                this.a = view.getLeft();
                this.b = view.getTop();
                this.c = view.getRight();
                this.d = view.getBottom();
                return this;
            }
        }

        static int e(d0 d0Var) {
            int i = d0Var.j;
            int i2 = i & 14;
            if (d0Var.v()) {
                return 4;
            }
            if ((i & 4) == 0) {
                int p = d0Var.p();
                int j = d0Var.j();
                if (p != -1 && j != -1 && p != j) {
                    return i2 | 2048;
                }
            }
            return i2;
        }

        public abstract boolean a(d0 d0Var, c cVar, c cVar2);

        public abstract boolean b(d0 d0Var, d0 d0Var2, c cVar, c cVar2);

        public abstract boolean c(d0 d0Var, c cVar, c cVar2);

        public abstract boolean d(d0 d0Var, c cVar, c cVar2);

        public abstract boolean f(d0 d0Var);

        public boolean g(d0 d0Var, List list) {
            return f(d0Var);
        }

        public final void h(d0 d0Var) {
            s(d0Var);
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(d0Var);
            }
        }

        public final void i() {
            if (this.b.size() <= 0) {
                this.b.clear();
            } else {
                g03.a(this.b.get(0));
                throw null;
            }
        }

        public abstract void j(d0 d0Var);

        public abstract void k();

        public long l() {
            return this.c;
        }

        public long m() {
            return this.f;
        }

        public long n() {
            return this.e;
        }

        public long o() {
            return this.d;
        }

        public abstract boolean p();

        public final boolean q(a aVar) {
            boolean p = p();
            if (aVar != null) {
                if (!p) {
                    aVar.a();
                    return p;
                }
                this.b.add(aVar);
            }
            return p;
        }

        public c r() {
            return new c();
        }

        public c t(a0 a0Var, d0 d0Var) {
            return r().a(d0Var);
        }

        public c u(a0 a0Var, d0 d0Var, int i, List list) {
            return r().a(d0Var);
        }

        public abstract void v();

        void w(b bVar) {
            this.a = bVar;
        }

        public void s(d0 d0Var) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class p {
        androidx.recyclerview.widget.c a;
        RecyclerView b;
        private final t.b c;
        private final t.b d;
        androidx.recyclerview.widget.t e;
        androidx.recyclerview.widget.t f;
        z g;
        boolean h;
        boolean i;
        boolean j;
        private boolean k;
        private boolean l;
        int m;
        boolean n;
        private int o;
        private int p;
        private int q;
        private int r;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a implements t.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.t.b
            public View a(int i) {
                return p.this.O(i);
            }

            @Override // androidx.recyclerview.widget.t.b
            public int b(View view) {
                return p.this.W(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.t.b
            public int c() {
                return p.this.j0();
            }

            @Override // androidx.recyclerview.widget.t.b
            public int d() {
                return p.this.t0() - p.this.k0();
            }

            @Override // androidx.recyclerview.widget.t.b
            public int e(View view) {
                return p.this.Z(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).rightMargin;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class b implements t.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.t.b
            public View a(int i) {
                return p.this.O(i);
            }

            @Override // androidx.recyclerview.widget.t.b
            public int b(View view) {
                return p.this.a0(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.t.b
            public int c() {
                return p.this.l0();
            }

            @Override // androidx.recyclerview.widget.t.b
            public int d() {
                return p.this.c0() - p.this.i0();
            }

            @Override // androidx.recyclerview.widget.t.b
            public int e(View view) {
                return p.this.U(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public interface c {
            void a(int i, int i2);
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static class d {
            public int a;
            public int b;
            public boolean c;
            public boolean d;
        }

        public p() {
            a aVar = new a();
            this.c = aVar;
            b bVar = new b();
            this.d = bVar;
            this.e = new androidx.recyclerview.widget.t(aVar);
            this.f = new androidx.recyclerview.widget.t(bVar);
            this.h = false;
            this.i = false;
            this.j = false;
            this.k = true;
            this.l = true;
        }

        private static boolean B0(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        private void B1(v vVar, int i, View view) {
            d0 i0 = RecyclerView.i0(view);
            if (i0.L()) {
                return;
            }
            if (i0.v() && !i0.x() && !this.b.x.m()) {
                w1(i);
                vVar.C(i0);
            } else {
                D(i);
                vVar.D(view);
                this.b.r.k(i0);
            }
        }

        private void E(int i, View view) {
            this.a.d(i);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        
            if (r5 == 1073741824) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int Q(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L1e
                if (r7 < 0) goto L13
            L10:
                r5 = 1073741824(0x40000000, float:2.0)
                goto L31
            L13:
                if (r7 != r1) goto L1b
                if (r5 == r2) goto L23
                if (r5 == 0) goto L1b
                if (r5 == r3) goto L23
            L1b:
                r5 = 0
                r7 = 0
                goto L31
            L1e:
                if (r7 < 0) goto L21
                goto L10
            L21:
                if (r7 != r1) goto L25
            L23:
                r7 = r4
                goto L31
            L25:
                if (r7 != r0) goto L1b
                if (r5 == r2) goto L2e
                if (r5 != r3) goto L2c
                goto L2e
            L2c:
                r5 = 0
                goto L23
            L2e:
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                goto L23
            L31:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.p.Q(int, int, int, int, boolean):int");
        }

        private int[] R(View view, Rect rect) {
            int j0 = j0();
            int l0 = l0();
            int t0 = t0() - k0();
            int c0 = c0() - i0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i = left - j0;
            int min = Math.min(0, i);
            int i2 = top - l0;
            int min2 = Math.min(0, i2);
            int i3 = width - t0;
            int max = Math.max(0, i3);
            int max2 = Math.max(0, height - c0);
            if (e0() != 1) {
                if (min == 0) {
                    min = Math.min(i, max);
                }
                max = min;
            } else if (max == 0) {
                max = Math.max(min, i3);
            }
            if (min2 == 0) {
                min2 = Math.min(i2, max2);
            }
            return new int[]{max, min2};
        }

        private void l(View view, int i, boolean z) {
            d0 i0 = RecyclerView.i0(view);
            if (z || i0.x()) {
                this.b.r.b(i0);
            } else {
                this.b.r.p(i0);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (i0.N() || i0.y()) {
                if (i0.y()) {
                    i0.M();
                } else {
                    i0.e();
                }
                this.a.c(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.b) {
                int m = this.a.m(view);
                if (i == -1) {
                    i = this.a.g();
                }
                if (m == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.Q());
                }
                if (m != i) {
                    this.b.y.H0(m, i);
                }
            } else {
                this.a.a(view, i, false);
                layoutParams.c = true;
                z zVar = this.g;
                if (zVar != null && zVar.h()) {
                    this.g.k(view);
                }
            }
            if (layoutParams.d) {
                i0.a.invalidate();
                layoutParams.d = false;
            }
        }

        public static d n0(Context context, AttributeSet attributeSet, int i, int i2) {
            d dVar = new d();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f22.f, i, i2);
            dVar.a = obtainStyledAttributes.getInt(f22.g, 1);
            dVar.b = obtainStyledAttributes.getInt(f22.q, 1);
            dVar.c = obtainStyledAttributes.getBoolean(f22.p, false);
            dVar.d = obtainStyledAttributes.getBoolean(f22.r, false);
            obtainStyledAttributes.recycle();
            return dVar;
        }

        public static int t(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
        }

        private boolean y0(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int j0 = j0();
            int l0 = l0();
            int t0 = t0() - k0();
            int c0 = c0() - i0();
            Rect rect = this.b.u;
            V(focusedChild, rect);
            return rect.left - i < t0 && rect.right - i > j0 && rect.top - i2 < c0 && rect.bottom - i2 > l0;
        }

        public int A(a0 a0Var) {
            return 0;
        }

        public boolean A0(v vVar, a0 a0Var) {
            return false;
        }

        public void A1() {
            this.h = true;
        }

        public int B(a0 a0Var) {
            return 0;
        }

        public void C(v vVar) {
            for (int P = P() - 1; P >= 0; P--) {
                B1(vVar, P, O(P));
            }
        }

        public boolean C0() {
            z zVar = this.g;
            return zVar != null && zVar.h();
        }

        public int C1(int i, v vVar, a0 a0Var) {
            return 0;
        }

        public void D(int i) {
            E(i, O(i));
        }

        public boolean D0(View view, boolean z, boolean z2) {
            boolean z3 = this.e.b(view, 24579) && this.f.b(view, 24579);
            return z ? z3 : !z3;
        }

        public void E0(View view, int i, int i2, int i3, int i4) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).b;
            view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
        }

        public int E1(int i, v vVar, a0 a0Var) {
            return 0;
        }

        void F(RecyclerView recyclerView) {
            this.i = true;
            M0(recyclerView);
        }

        public void F0(View view, int i, int i2, int i3, int i4) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        void F1(RecyclerView recyclerView) {
            G1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        void G(RecyclerView recyclerView, v vVar) {
            this.i = false;
            O0(recyclerView, vVar);
        }

        public void G0(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect n0 = this.b.n0(view);
            int i3 = i + n0.left + n0.right;
            int i4 = i2 + n0.top + n0.bottom;
            int Q = Q(t0(), u0(), j0() + k0() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, q());
            int Q2 = Q(c0(), d0(), l0() + i0() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, r());
            if (L1(view, Q, Q2, layoutParams)) {
                view.measure(Q, Q2);
            }
        }

        void G1(int i, int i2) {
            this.q = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.o = mode;
            if (mode == 0 && !RecyclerView.P0) {
                this.q = 0;
            }
            this.r = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.p = mode2;
            if (mode2 != 0 || RecyclerView.P0) {
                return;
            }
            this.r = 0;
        }

        public View H(View view) {
            View T;
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || (T = recyclerView.T(view)) == null || this.a.n(T)) {
                return null;
            }
            return T;
        }

        public void H0(int i, int i2) {
            View O = O(i);
            if (O != null) {
                D(i);
                n(O, i2);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.b.toString());
            }
        }

        public void H1(int i, int i2) {
            this.b.setMeasuredDimension(i, i2);
        }

        public View I(int i) {
            int P = P();
            for (int i2 = 0; i2 < P; i2++) {
                View O = O(i2);
                d0 i0 = RecyclerView.i0(O);
                if (i0 != null && i0.o() == i && !i0.L() && (this.b.t0.e() || !i0.x())) {
                    return O;
                }
            }
            return null;
        }

        public void I0(int i) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.D0(i);
            }
        }

        public void I1(Rect rect, int i, int i2) {
            H1(t(i, rect.width() + j0() + k0(), h0()), t(i2, rect.height() + l0() + i0(), g0()));
        }

        public abstract LayoutParams J();

        public void J0(int i) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.E0(i);
            }
        }

        void J1(int i, int i2) {
            int P = P();
            if (P == 0) {
                this.b.x(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < P; i7++) {
                View O = O(i7);
                Rect rect = this.b.u;
                V(O, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.b.u.set(i5, i6, i3, i4);
            I1(this.b.u, i, i2);
        }

        public LayoutParams K(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        void K1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.b = null;
                this.a = null;
                this.q = 0;
                this.r = 0;
            } else {
                this.b = recyclerView;
                this.a = recyclerView.q;
                this.q = recyclerView.getWidth();
                this.r = recyclerView.getHeight();
            }
            this.o = 1073741824;
            this.p = 1073741824;
        }

        public LayoutParams L(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
        }

        public boolean L0(RecyclerView recyclerView, ArrayList arrayList, int i, int i2) {
            return false;
        }

        boolean L1(View view, int i, int i2, LayoutParams layoutParams) {
            return (!view.isLayoutRequested() && this.k && B0(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && B0(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        public int M() {
            return -1;
        }

        boolean M1() {
            return false;
        }

        public int N(View view) {
            return ((LayoutParams) view.getLayoutParams()).b.bottom;
        }

        boolean N1(View view, int i, int i2, LayoutParams layoutParams) {
            return (this.k && B0(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && B0(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        public View O(int i) {
            androidx.recyclerview.widget.c cVar = this.a;
            if (cVar != null) {
                return cVar.f(i);
            }
            return null;
        }

        public void O0(RecyclerView recyclerView, v vVar) {
            N0(recyclerView);
        }

        public void O1(RecyclerView recyclerView, a0 a0Var, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public int P() {
            androidx.recyclerview.widget.c cVar = this.a;
            if (cVar != null) {
                return cVar.g();
            }
            return 0;
        }

        public View P0(View view, int i, v vVar, a0 a0Var) {
            return null;
        }

        public void P1(z zVar) {
            z zVar2 = this.g;
            if (zVar2 != null && zVar != zVar2 && zVar2.h()) {
                this.g.r();
            }
            this.g = zVar;
            zVar.q(this.b, this);
        }

        public void Q0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.b;
            R0(recyclerView.n, recyclerView.t0, accessibilityEvent);
        }

        void Q1() {
            z zVar = this.g;
            if (zVar != null) {
                zVar.r();
            }
        }

        public void R0(v vVar, a0 a0Var, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            h hVar = this.b.x;
            if (hVar != null) {
                accessibilityEvent.setItemCount(hVar.a());
            }
        }

        public boolean R1() {
            return false;
        }

        public boolean S() {
            RecyclerView recyclerView = this.b;
            return recyclerView != null && recyclerView.s;
        }

        void S0(j1 j1Var) {
            RecyclerView recyclerView = this.b;
            T0(recyclerView.n, recyclerView.t0, j1Var);
        }

        public int T(v vVar, a0 a0Var) {
            return -1;
        }

        public void T0(v vVar, a0 a0Var, j1 j1Var) {
            if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
                j1Var.a(8192);
                j1Var.L0(true);
            }
            if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
                j1Var.a(4096);
                j1Var.L0(true);
            }
            j1Var.q0(j1.e.b(p0(vVar, a0Var), T(vVar, a0Var), A0(vVar, a0Var), q0(vVar, a0Var)));
        }

        public int U(View view) {
            return view.getBottom() + N(view);
        }

        void U0(View view, j1 j1Var) {
            d0 i0 = RecyclerView.i0(view);
            if (i0 == null || i0.x() || this.a.n(i0.a)) {
                return;
            }
            RecyclerView recyclerView = this.b;
            V0(recyclerView.n, recyclerView.t0, view, j1Var);
        }

        public void V(View view, Rect rect) {
            RecyclerView.k0(view, rect);
        }

        public int W(View view) {
            return view.getLeft() - f0(view);
        }

        public View W0(View view, int i) {
            return null;
        }

        public int X(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int Y(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int Z(View view) {
            return view.getRight() + o0(view);
        }

        public int a() {
            RecyclerView recyclerView = this.b;
            h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.a();
            }
            return 0;
        }

        public int a0(View view) {
            return view.getTop() - r0(view);
        }

        public View b0() {
            View focusedChild;
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int c0() {
            return this.r;
        }

        public void c1(RecyclerView recyclerView, int i, int i2, Object obj) {
            b1(recyclerView, i, i2);
        }

        public int d0() {
            return this.p;
        }

        public abstract void d1(v vVar, a0 a0Var);

        public int e0() {
            return ix2.C(this.b);
        }

        public int f0(View view) {
            return ((LayoutParams) view.getLayoutParams()).b.left;
        }

        public void f1(v vVar, a0 a0Var, int i, int i2) {
            this.b.x(i, i2);
        }

        public int g0() {
            return ix2.D(this.b);
        }

        public boolean g1(RecyclerView recyclerView, View view, View view2) {
            return C0() || recyclerView.x0();
        }

        public void h(View view) {
            i(view, -1);
        }

        public int h0() {
            return ix2.E(this.b);
        }

        public boolean h1(RecyclerView recyclerView, a0 a0Var, View view, View view2) {
            return g1(recyclerView, view, view2);
        }

        public void i(View view, int i) {
            l(view, i, true);
        }

        public int i0() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public void j(View view) {
            k(view, -1);
        }

        public int j0() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public Parcelable j1() {
            return null;
        }

        public void k(View view, int i) {
            l(view, i, false);
        }

        public int k0() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int l0() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        void l1(z zVar) {
            if (this.g == zVar) {
                this.g = null;
            }
        }

        public void m(String str) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.p(str);
            }
        }

        public int m0(View view) {
            return ((LayoutParams) view.getLayoutParams()).a();
        }

        boolean m1(int i, Bundle bundle) {
            RecyclerView recyclerView = this.b;
            return n1(recyclerView.n, recyclerView.t0, i, bundle);
        }

        public void n(View view, int i) {
            o(view, i, (LayoutParams) view.getLayoutParams());
        }

        public boolean n1(v vVar, a0 a0Var, int i, Bundle bundle) {
            int c0;
            int t0;
            int i2;
            int i3;
            RecyclerView recyclerView = this.b;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                c0 = recyclerView.canScrollVertically(1) ? (c0() - l0()) - i0() : 0;
                if (this.b.canScrollHorizontally(1)) {
                    t0 = (t0() - j0()) - k0();
                    i2 = c0;
                    i3 = t0;
                }
                i2 = c0;
                i3 = 0;
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                c0 = recyclerView.canScrollVertically(-1) ? -((c0() - l0()) - i0()) : 0;
                if (this.b.canScrollHorizontally(-1)) {
                    t0 = -((t0() - j0()) - k0());
                    i2 = c0;
                    i3 = t0;
                }
                i2 = c0;
                i3 = 0;
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.b.t1(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void o(View view, int i, LayoutParams layoutParams) {
            d0 i0 = RecyclerView.i0(view);
            if (i0.x()) {
                this.b.r.b(i0);
            } else {
                this.b.r.p(i0);
            }
            this.a.c(view, i, layoutParams, i0.x());
        }

        public int o0(View view) {
            return ((LayoutParams) view.getLayoutParams()).b.right;
        }

        boolean o1(View view, int i, Bundle bundle) {
            RecyclerView recyclerView = this.b;
            return p1(recyclerView.n, recyclerView.t0, view, i, bundle);
        }

        public void p(View view, Rect rect) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.n0(view));
            }
        }

        public int p0(v vVar, a0 a0Var) {
            return -1;
        }

        public boolean p1(v vVar, a0 a0Var, View view, int i, Bundle bundle) {
            return false;
        }

        public boolean q() {
            return false;
        }

        public int q0(v vVar, a0 a0Var) {
            return 0;
        }

        public void q1(v vVar) {
            for (int P = P() - 1; P >= 0; P--) {
                if (!RecyclerView.i0(O(P)).L()) {
                    t1(P, vVar);
                }
            }
        }

        public boolean r() {
            return false;
        }

        public int r0(View view) {
            return ((LayoutParams) view.getLayoutParams()).b.top;
        }

        void r1(v vVar) {
            int j = vVar.j();
            for (int i = j - 1; i >= 0; i--) {
                View n = vVar.n(i);
                d0 i0 = RecyclerView.i0(n);
                if (!i0.L()) {
                    i0.I(false);
                    if (i0.z()) {
                        this.b.removeDetachedView(n, false);
                    }
                    m mVar = this.b.b0;
                    if (mVar != null) {
                        mVar.j(i0);
                    }
                    i0.I(true);
                    vVar.y(n);
                }
            }
            vVar.e();
            if (j > 0) {
                this.b.invalidate();
            }
        }

        public boolean s(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        public void s0(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.b.w;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void s1(View view, v vVar) {
            v1(view);
            vVar.B(view);
        }

        public int t0() {
            return this.q;
        }

        public void t1(int i, v vVar) {
            View O = O(i);
            w1(i);
            vVar.B(O);
        }

        public int u0() {
            return this.o;
        }

        public boolean u1(Runnable runnable) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        boolean v0() {
            int P = P();
            for (int i = 0; i < P; i++) {
                ViewGroup.LayoutParams layoutParams = O(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void v1(View view) {
            this.a.p(view);
        }

        public int w(a0 a0Var) {
            return 0;
        }

        public boolean w0() {
            return this.i;
        }

        public void w1(int i) {
            if (O(i) != null) {
                this.a.q(i);
            }
        }

        public int x(a0 a0Var) {
            return 0;
        }

        public abstract boolean x0();

        public boolean x1(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return y1(recyclerView, view, rect, z, false);
        }

        public int y(a0 a0Var) {
            return 0;
        }

        public boolean y1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] R = R(view, rect);
            int i = R[0];
            int i2 = R[1];
            if ((z2 && !y0(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.q1(i, i2);
            }
            return true;
        }

        public int z(a0 a0Var) {
            return 0;
        }

        public final boolean z0() {
            return this.l;
        }

        public void z1() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void D1(int i) {
        }

        public void M0(RecyclerView recyclerView) {
        }

        public void N0(RecyclerView recyclerView) {
        }

        public void Y0(RecyclerView recyclerView) {
        }

        public void e1(a0 a0Var) {
        }

        public void i1(Parcelable parcelable) {
        }

        public void k1(int i) {
        }

        public void K0(h hVar, h hVar2) {
        }

        public void v(int i, c cVar) {
        }

        public void X0(RecyclerView recyclerView, int i, int i2) {
        }

        public void a1(RecyclerView recyclerView, int i, int i2) {
        }

        public void b1(RecyclerView recyclerView, int i, int i2) {
        }

        public void V0(v vVar, a0 a0Var, View view, j1 j1Var) {
        }

        public void Z0(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        public void u(int i, int i2, a0 a0Var, c cVar) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public final class v {
        final ArrayList a;
        ArrayList b;
        final ArrayList c;
        private final List d;
        private int e;
        int f;
        u g;

        public v() {
            ArrayList arrayList = new ArrayList();
            this.a = arrayList;
            this.b = null;
            this.c = new ArrayList();
            this.d = Collections.unmodifiableList(arrayList);
            this.e = 2;
            this.f = 2;
        }

        private boolean H(d0 d0Var, int i, int i2, long j) {
            d0Var.s = null;
            d0Var.r = RecyclerView.this;
            int n = d0Var.n();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.g.k(n, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.x.e(d0Var, i);
            this.g.d(d0Var.n(), RecyclerView.this.getNanoTime() - nanoTime);
            b(d0Var);
            if (!RecyclerView.this.t0.e()) {
                return true;
            }
            d0Var.g = i2;
            return true;
        }

        private void b(d0 d0Var) {
            if (RecyclerView.this.w0()) {
                View view = d0Var.a;
                if (ix2.A(view) == 0) {
                    ix2.A0(view, 1);
                }
                androidx.recyclerview.widget.p pVar = RecyclerView.this.A0;
                if (pVar == null) {
                    return;
                }
                defpackage.b0 n = pVar.n();
                if (n instanceof p.a) {
                    ((p.a) n).o(view);
                }
                ix2.q0(view, n);
            }
        }

        private void q(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(d0 d0Var) {
            View view = d0Var.a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        void A(int i) {
            a((d0) this.c.get(i), true);
            this.c.remove(i);
        }

        public void B(View view) {
            d0 i0 = RecyclerView.i0(view);
            if (i0.z()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (i0.y()) {
                i0.M();
            } else if (i0.N()) {
                i0.e();
            }
            C(i0);
            if (RecyclerView.this.b0 == null || i0.w()) {
                return;
            }
            RecyclerView.this.b0.j(i0);
        }

        void C(d0 d0Var) {
            boolean z;
            boolean z2 = true;
            if (d0Var.y() || d0Var.a.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(d0Var.y());
                sb.append(" isAttached:");
                sb.append(d0Var.a.getParent() != null);
                sb.append(RecyclerView.this.Q());
                throw new IllegalArgumentException(sb.toString());
            }
            if (d0Var.z()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + d0Var + RecyclerView.this.Q());
            }
            if (d0Var.L()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.Q());
            }
            boolean h = d0Var.h();
            h hVar = RecyclerView.this.x;
            if ((hVar != null && h && hVar.A(d0Var)) || d0Var.w()) {
                if (this.f <= 0 || d0Var.r(526)) {
                    z = false;
                } else {
                    int size = this.c.size();
                    if (size >= this.f && size > 0) {
                        A(0);
                        size--;
                    }
                    if (RecyclerView.R0 && size > 0 && !RecyclerView.this.s0.d(d0Var.c)) {
                        int i = size - 1;
                        while (i >= 0) {
                            if (!RecyclerView.this.s0.d(((d0) this.c.get(i)).c)) {
                                break;
                            } else {
                                i--;
                            }
                        }
                        size = i + 1;
                    }
                    this.c.add(size, d0Var);
                    z = true;
                }
                if (!z) {
                    a(d0Var, true);
                    r1 = z;
                    RecyclerView.this.r.q(d0Var);
                    if (r1 && !z2 && h) {
                        d0Var.s = null;
                        d0Var.r = null;
                        return;
                    }
                    return;
                }
                r1 = z;
            }
            z2 = false;
            RecyclerView.this.r.q(d0Var);
            if (r1) {
            }
        }

        void D(View view) {
            d0 i0 = RecyclerView.i0(view);
            if (!i0.r(12) && i0.A() && !RecyclerView.this.q(i0)) {
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                i0.J(this, true);
                this.b.add(i0);
                return;
            }
            if (!i0.v() || i0.x() || RecyclerView.this.x.m()) {
                i0.J(this, false);
                this.a.add(i0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.Q());
            }
        }

        void E(u uVar) {
            u uVar2 = this.g;
            if (uVar2 != null) {
                uVar2.c();
            }
            this.g = uVar;
            if (uVar == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.g.a();
        }

        public void G(int i) {
            this.e = i;
            K();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01cb A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01af  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        androidx.recyclerview.widget.RecyclerView.d0 I(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 522
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.v.I(int, boolean, long):androidx.recyclerview.widget.RecyclerView$d0");
        }

        void J(d0 d0Var) {
            if (d0Var.o) {
                this.b.remove(d0Var);
            } else {
                this.a.remove(d0Var);
            }
            d0Var.n = null;
            d0Var.o = false;
            d0Var.e();
        }

        void K() {
            p pVar = RecyclerView.this.y;
            this.f = this.e + (pVar != null ? pVar.m : 0);
            for (int size = this.c.size() - 1; size >= 0 && this.c.size() > this.f; size--) {
                A(size);
            }
        }

        boolean L(d0 d0Var) {
            if (d0Var.x()) {
                return RecyclerView.this.t0.e();
            }
            int i = d0Var.c;
            if (i >= 0 && i < RecyclerView.this.x.a()) {
                if (RecyclerView.this.t0.e() || RecyclerView.this.x.j(d0Var.c) == d0Var.n()) {
                    return !RecyclerView.this.x.m() || d0Var.m() == RecyclerView.this.x.i(d0Var.c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + d0Var + RecyclerView.this.Q());
        }

        void M(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                d0 d0Var = (d0) this.c.get(size);
                if (d0Var != null && (i3 = d0Var.c) >= i && i3 < i4) {
                    d0Var.b(2);
                    A(size);
                }
            }
        }

        void a(d0 d0Var, boolean z) {
            RecyclerView.s(d0Var);
            View view = d0Var.a;
            androidx.recyclerview.widget.p pVar = RecyclerView.this.A0;
            if (pVar != null) {
                defpackage.b0 n = pVar.n();
                ix2.q0(view, n instanceof p.a ? ((p.a) n).n(view) : null);
            }
            if (z) {
                g(d0Var);
            }
            d0Var.s = null;
            d0Var.r = null;
            i().i(d0Var);
        }

        public void c() {
            this.a.clear();
            z();
        }

        void d() {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                ((d0) this.c.get(i)).c();
            }
            int size2 = this.a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((d0) this.a.get(i2)).c();
            }
            ArrayList arrayList = this.b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((d0) this.b.get(i3)).c();
                }
            }
        }

        void e() {
            this.a.clear();
            ArrayList arrayList = this.b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i) {
            if (i >= 0 && i < RecyclerView.this.t0.b()) {
                return !RecyclerView.this.t0.e() ? i : RecyclerView.this.p.m(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.t0.b() + RecyclerView.this.Q());
        }

        void g(d0 d0Var) {
            RecyclerView.this.getClass();
            if (RecyclerView.this.z.size() > 0) {
                g03.a(RecyclerView.this.z.get(0));
                throw null;
            }
            h hVar = RecyclerView.this.x;
            if (hVar != null) {
                hVar.D(d0Var);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.t0 != null) {
                recyclerView.r.q(d0Var);
            }
        }

        d0 h(int i) {
            int size;
            int m;
            ArrayList arrayList = this.b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    d0 d0Var = (d0) this.b.get(i2);
                    if (!d0Var.N() && d0Var.o() == i) {
                        d0Var.b(32);
                        return d0Var;
                    }
                }
                if (RecyclerView.this.x.m() && (m = RecyclerView.this.p.m(i)) > 0 && m < RecyclerView.this.x.a()) {
                    long i3 = RecyclerView.this.x.i(m);
                    for (int i4 = 0; i4 < size; i4++) {
                        d0 d0Var2 = (d0) this.b.get(i4);
                        if (!d0Var2.N() && d0Var2.m() == i3) {
                            d0Var2.b(32);
                            return d0Var2;
                        }
                    }
                }
            }
            return null;
        }

        u i() {
            if (this.g == null) {
                this.g = new u();
            }
            return this.g;
        }

        int j() {
            return this.a.size();
        }

        public List k() {
            return this.d;
        }

        d0 l(long j, int i, boolean z) {
            for (int size = this.a.size() - 1; size >= 0; size--) {
                d0 d0Var = (d0) this.a.get(size);
                if (d0Var.m() == j && !d0Var.N()) {
                    if (i == d0Var.n()) {
                        d0Var.b(32);
                        if (d0Var.x() && !RecyclerView.this.t0.e()) {
                            d0Var.H(2, 14);
                        }
                        return d0Var;
                    }
                    if (!z) {
                        this.a.remove(size);
                        RecyclerView.this.removeDetachedView(d0Var.a, false);
                        y(d0Var.a);
                    }
                }
            }
            int size2 = this.c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                d0 d0Var2 = (d0) this.c.get(size2);
                if (d0Var2.m() == j && !d0Var2.t()) {
                    if (i == d0Var2.n()) {
                        if (!z) {
                            this.c.remove(size2);
                        }
                        return d0Var2;
                    }
                    if (!z) {
                        A(size2);
                        return null;
                    }
                }
            }
        }

        d0 m(int i, boolean z) {
            View e;
            int size = this.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                d0 d0Var = (d0) this.a.get(i2);
                if (!d0Var.N() && d0Var.o() == i && !d0Var.v() && (RecyclerView.this.t0.h || !d0Var.x())) {
                    d0Var.b(32);
                    return d0Var;
                }
            }
            if (z || (e = RecyclerView.this.q.e(i)) == null) {
                int size2 = this.c.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    d0 d0Var2 = (d0) this.c.get(i3);
                    if (!d0Var2.v() && d0Var2.o() == i && !d0Var2.t()) {
                        if (!z) {
                            this.c.remove(i3);
                        }
                        return d0Var2;
                    }
                }
                return null;
            }
            d0 i0 = RecyclerView.i0(e);
            RecyclerView.this.q.s(e);
            int m = RecyclerView.this.q.m(e);
            if (m != -1) {
                RecyclerView.this.q.d(m);
                D(e);
                i0.b(8224);
                return i0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + i0 + RecyclerView.this.Q());
        }

        View n(int i) {
            return ((d0) this.a.get(i)).a;
        }

        public View o(int i) {
            return p(i, false);
        }

        View p(int i, boolean z) {
            return I(i, z, Long.MAX_VALUE).a;
        }

        void s() {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                LayoutParams layoutParams = (LayoutParams) ((d0) this.c.get(i)).a.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.c = true;
                }
            }
        }

        void t() {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                d0 d0Var = (d0) this.c.get(i);
                if (d0Var != null) {
                    d0Var.b(6);
                    d0Var.a(null);
                }
            }
            h hVar = RecyclerView.this.x;
            if (hVar == null || !hVar.m()) {
                z();
            }
        }

        void u(int i, int i2) {
            int size = this.c.size();
            for (int i3 = 0; i3 < size; i3++) {
                d0 d0Var = (d0) this.c.get(i3);
                if (d0Var != null && d0Var.c >= i) {
                    d0Var.C(i2, false);
                }
            }
        }

        void v(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.c.size();
            for (int i7 = 0; i7 < size; i7++) {
                d0 d0Var = (d0) this.c.get(i7);
                if (d0Var != null && (i6 = d0Var.c) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        d0Var.C(i2 - i, false);
                    } else {
                        d0Var.C(i3, false);
                    }
                }
            }
        }

        void w(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                d0 d0Var = (d0) this.c.get(size);
                if (d0Var != null) {
                    int i4 = d0Var.c;
                    if (i4 >= i3) {
                        d0Var.C(-i2, z);
                    } else if (i4 >= i) {
                        d0Var.b(8);
                        A(size);
                    }
                }
            }
        }

        void x(h hVar, h hVar2, boolean z) {
            c();
            i().h(hVar, hVar2, z);
        }

        void y(View view) {
            d0 i0 = RecyclerView.i0(view);
            i0.n = null;
            i0.o = false;
            i0.e();
            C(i0);
        }

        void z() {
            for (int size = this.c.size() - 1; size >= 0; size--) {
                A(size);
            }
            this.c.clear();
            if (RecyclerView.R0) {
                RecyclerView.this.s0.b();
            }
        }

        void F(b0 b0Var) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class y implements s {
        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void e(boolean z) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        }
    }

    public void I0(View view) {
    }

    public void J0(View view) {
    }

    public void O0(int i2) {
    }

    @Deprecated
    public void setRecyclerListener(w wVar) {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class o {
        public void f(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void g(Rect rect, View view, RecyclerView recyclerView, a0 a0Var) {
            f(rect, ((LayoutParams) view.getLayoutParams()).a(), recyclerView);
        }

        public void i(Canvas canvas, RecyclerView recyclerView, a0 a0Var) {
            h(canvas, recyclerView);
        }

        public void k(Canvas canvas, RecyclerView recyclerView, a0 a0Var) {
            j(canvas, recyclerView);
        }

        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void j(Canvas canvas, RecyclerView recyclerView) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class t {
        public void a(RecyclerView recyclerView, int i) {
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
        }
    }

    public void P0(int i2, int i3) {
    }
}
