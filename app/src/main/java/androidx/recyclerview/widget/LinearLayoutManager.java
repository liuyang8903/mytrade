package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.p implements i.h, RecyclerView.z.b {
    int A;
    int B;
    private boolean C;
    SavedState D;
    final a E;
    private final b F;
    private int G;
    private int[] H;
    int s;
    private c t;
    n u;
    private boolean v;
    private boolean w;
    boolean x;
    private boolean y;
    private boolean z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int m;
        int n;
        boolean o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState() {
        }

        boolean a() {
            return this.m >= 0;
        }

        void b() {
            this.m = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.m);
            parcel.writeInt(this.n);
            parcel.writeInt(this.o ? 1 : 0);
        }

        SavedState(Parcel parcel) {
            this.m = parcel.readInt();
            this.n = parcel.readInt();
            this.o = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.m = savedState.m;
            this.n = savedState.n;
            this.o = savedState.o;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a {
        n a;
        int b;
        int c;
        boolean d;
        boolean e;

        a() {
            e();
        }

        void a() {
            this.c = this.d ? this.a.i() : this.a.m();
        }

        public void b(View view, int i) {
            if (this.d) {
                this.c = this.a.d(view) + this.a.o();
            } else {
                this.c = this.a.g(view);
            }
            this.b = i;
        }

        public void c(View view, int i) {
            int o = this.a.o();
            if (o >= 0) {
                b(view, i);
                return;
            }
            this.b = i;
            if (this.d) {
                int i2 = (this.a.i() - o) - this.a.d(view);
                this.c = this.a.i() - i2;
                if (i2 > 0) {
                    int e = this.c - this.a.e(view);
                    int m = this.a.m();
                    int min = e - (m + Math.min(this.a.g(view) - m, 0));
                    if (min < 0) {
                        this.c += Math.min(i2, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int g = this.a.g(view);
            int m2 = g - this.a.m();
            this.c = g;
            if (m2 > 0) {
                int i3 = (this.a.i() - Math.min(0, (this.a.i() - o) - this.a.d(view))) - (g + this.a.e(view));
                if (i3 < 0) {
                    this.c -= Math.min(m2, -i3);
                }
            }
        }

        boolean d(View view, RecyclerView.a0 a0Var) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.c() && layoutParams.a() >= 0 && layoutParams.a() < a0Var.b();
        }

        void e() {
            this.b = -1;
            this.c = Integer.MIN_VALUE;
            this.d = false;
            this.e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected static class b {
        public int a;
        public boolean b;
        public boolean c;
        public boolean d;

        protected b() {
        }

        void a() {
            this.a = 0;
            this.b = false;
            this.c = false;
            this.d = false;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class c {
        int b;
        int c;
        int d;
        int e;
        int f;
        int g;
        int k;
        boolean m;
        boolean a = true;
        int h = 0;
        int i = 0;
        boolean j = false;
        List l = null;

        c() {
        }

        private View e() {
            int size = this.l.size();
            for (int i = 0; i < size; i++) {
                View view = ((RecyclerView.d0) this.l.get(i)).a;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.c() && this.d == layoutParams.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View f = f(view);
            if (f == null) {
                this.d = -1;
            } else {
                this.d = ((RecyclerView.LayoutParams) f.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.a0 a0Var) {
            int i = this.d;
            return i >= 0 && i < a0Var.b();
        }

        View d(RecyclerView.v vVar) {
            if (this.l != null) {
                return e();
            }
            View o = vVar.o(this.d);
            this.d += this.e;
            return o;
        }

        public View f(View view) {
            int a;
            int size = this.l.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = ((RecyclerView.d0) this.l.get(i2)).a;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.c() && (a = (layoutParams.a() - this.d) * this.e) >= 0 && a < i) {
                    if (a == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i = a;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    private void A2(RecyclerView.v vVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                t1(i, vVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                t1(i3, vVar);
            }
        }
    }

    private void B2(RecyclerView.v vVar, int i, int i2) {
        int P = P();
        if (i < 0) {
            return;
        }
        int h = (this.u.h() - i) + i2;
        if (this.x) {
            for (int i3 = 0; i3 < P; i3++) {
                View O = O(i3);
                if (this.u.g(O) < h || this.u.q(O) < h) {
                    A2(vVar, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = P - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View O2 = O(i5);
            if (this.u.g(O2) < h || this.u.q(O2) < h) {
                A2(vVar, i4, i5);
                return;
            }
        }
    }

    private void C2(RecyclerView.v vVar, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int P = P();
        if (!this.x) {
            for (int i4 = 0; i4 < P; i4++) {
                View O = O(i4);
                if (this.u.d(O) > i3 || this.u.p(O) > i3) {
                    A2(vVar, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = P - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View O2 = O(i6);
            if (this.u.d(O2) > i3 || this.u.p(O2) > i3) {
                A2(vVar, i5, i6);
                return;
            }
        }
    }

    private void E2() {
        if (this.s == 1 || !u2()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    private boolean K2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar) {
        View n2;
        boolean z = false;
        if (P() == 0) {
            return false;
        }
        View b0 = b0();
        if (b0 != null && aVar.d(b0, a0Var)) {
            aVar.c(b0, m0(b0));
            return true;
        }
        boolean z2 = this.v;
        boolean z3 = this.y;
        if (z2 != z3 || (n2 = n2(vVar, a0Var, aVar.d, z3)) == null) {
            return false;
        }
        aVar.b(n2, m0(n2));
        if (!a0Var.e() && R1()) {
            int g = this.u.g(n2);
            int d = this.u.d(n2);
            int m = this.u.m();
            int i = this.u.i();
            boolean z4 = d <= m && g < m;
            if (g >= i && d > i) {
                z = true;
            }
            if (z4 || z) {
                if (aVar.d) {
                    m = i;
                }
                aVar.c = m;
            }
        }
        return true;
    }

    private boolean L2(RecyclerView.a0 a0Var, a aVar) {
        int i;
        if (!a0Var.e() && (i = this.A) != -1) {
            if (i >= 0 && i < a0Var.b()) {
                aVar.b = this.A;
                SavedState savedState = this.D;
                if (savedState != null && savedState.a()) {
                    boolean z = this.D.o;
                    aVar.d = z;
                    if (z) {
                        aVar.c = this.u.i() - this.D.n;
                    } else {
                        aVar.c = this.u.m() + this.D.n;
                    }
                    return true;
                }
                if (this.B != Integer.MIN_VALUE) {
                    boolean z2 = this.x;
                    aVar.d = z2;
                    if (z2) {
                        aVar.c = this.u.i() - this.B;
                    } else {
                        aVar.c = this.u.m() + this.B;
                    }
                    return true;
                }
                View I = I(this.A);
                if (I == null) {
                    if (P() > 0) {
                        aVar.d = (this.A < m0(O(0))) == this.x;
                    }
                    aVar.a();
                } else {
                    if (this.u.e(I) > this.u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.u.g(I) - this.u.m() < 0) {
                        aVar.c = this.u.m();
                        aVar.d = false;
                        return true;
                    }
                    if (this.u.i() - this.u.d(I) < 0) {
                        aVar.c = this.u.i();
                        aVar.d = true;
                        return true;
                    }
                    aVar.c = aVar.d ? this.u.d(I) + this.u.o() : this.u.g(I);
                }
                return true;
            }
            this.A = -1;
            this.B = Integer.MIN_VALUE;
        }
        return false;
    }

    private void M2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar) {
        if (L2(a0Var, aVar) || K2(vVar, a0Var, aVar)) {
            return;
        }
        aVar.a();
        aVar.b = this.y ? a0Var.b() - 1 : 0;
    }

    private void N2(int i, int i2, boolean z, RecyclerView.a0 a0Var) {
        int m;
        this.t.m = D2();
        this.t.f = i;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        S1(a0Var, iArr);
        int max = Math.max(0, this.H[0]);
        int max2 = Math.max(0, this.H[1]);
        boolean z2 = i == 1;
        c cVar = this.t;
        int i3 = z2 ? max2 : max;
        cVar.h = i3;
        if (!z2) {
            max = max2;
        }
        cVar.i = max;
        if (z2) {
            cVar.h = i3 + this.u.j();
            View q2 = q2();
            c cVar2 = this.t;
            cVar2.e = this.x ? -1 : 1;
            int m0 = m0(q2);
            c cVar3 = this.t;
            cVar2.d = m0 + cVar3.e;
            cVar3.b = this.u.d(q2);
            m = this.u.d(q2) - this.u.i();
        } else {
            View r2 = r2();
            this.t.h += this.u.m();
            c cVar4 = this.t;
            cVar4.e = this.x ? 1 : -1;
            int m02 = m0(r2);
            c cVar5 = this.t;
            cVar4.d = m02 + cVar5.e;
            cVar5.b = this.u.g(r2);
            m = (-this.u.g(r2)) + this.u.m();
        }
        c cVar6 = this.t;
        cVar6.c = i2;
        if (z) {
            cVar6.c = i2 - m;
        }
        cVar6.g = m;
    }

    private void O2(int i, int i2) {
        this.t.c = this.u.i() - i2;
        c cVar = this.t;
        cVar.e = this.x ? -1 : 1;
        cVar.d = i;
        cVar.f = 1;
        cVar.b = i2;
        cVar.g = Integer.MIN_VALUE;
    }

    private void P2(a aVar) {
        O2(aVar.b, aVar.c);
    }

    private void Q2(int i, int i2) {
        this.t.c = i2 - this.u.m();
        c cVar = this.t;
        cVar.d = i;
        cVar.e = this.x ? 1 : -1;
        cVar.f = -1;
        cVar.b = i2;
        cVar.g = Integer.MIN_VALUE;
    }

    private void R2(a aVar) {
        Q2(aVar.b, aVar.c);
    }

    private int U1(RecyclerView.a0 a0Var) {
        if (P() == 0) {
            return 0;
        }
        Z1();
        return q.a(a0Var, this.u, e2(!this.z, true), d2(!this.z, true), this, this.z);
    }

    private int V1(RecyclerView.a0 a0Var) {
        if (P() == 0) {
            return 0;
        }
        Z1();
        return q.b(a0Var, this.u, e2(!this.z, true), d2(!this.z, true), this, this.z, this.x);
    }

    private int W1(RecyclerView.a0 a0Var) {
        if (P() == 0) {
            return 0;
        }
        Z1();
        return q.c(a0Var, this.u, e2(!this.z, true), d2(!this.z, true), this, this.z);
    }

    private View c2() {
        return j2(0, P());
    }

    private View h2() {
        return j2(P() - 1, -1);
    }

    private View l2() {
        return this.x ? c2() : h2();
    }

    private View m2() {
        return this.x ? h2() : c2();
    }

    private int o2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int i2;
        int i3 = this.u.i() - i;
        if (i3 <= 0) {
            return 0;
        }
        int i4 = -F2(-i3, vVar, a0Var);
        int i5 = i + i4;
        if (!z || (i2 = this.u.i() - i5) <= 0) {
            return i4;
        }
        this.u.r(i2);
        return i2 + i4;
    }

    private int p2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int m;
        int m2 = i - this.u.m();
        if (m2 <= 0) {
            return 0;
        }
        int i2 = -F2(m2, vVar, a0Var);
        int i3 = i + i2;
        if (!z || (m = i3 - this.u.m()) <= 0) {
            return i2;
        }
        this.u.r(-m);
        return i2 - m;
    }

    private View q2() {
        return O(this.x ? 0 : P() - 1);
    }

    private View r2() {
        return O(this.x ? P() - 1 : 0);
    }

    private void x2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, int i2) {
        if (!a0Var.g() || P() == 0 || a0Var.e() || !R1()) {
            return;
        }
        List k = vVar.k();
        int size = k.size();
        int m0 = m0(O(0));
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView.d0 d0Var = (RecyclerView.d0) k.get(i5);
            if (!d0Var.x()) {
                if ((d0Var.o() < m0) != this.x) {
                    i3 += this.u.e(d0Var.a);
                } else {
                    i4 += this.u.e(d0Var.a);
                }
            }
        }
        this.t.l = k;
        if (i3 > 0) {
            Q2(m0(r2()), i);
            c cVar = this.t;
            cVar.h = i3;
            cVar.c = 0;
            cVar.a();
            a2(vVar, this.t, a0Var, false);
        }
        if (i4 > 0) {
            O2(m0(q2()), i2);
            c cVar2 = this.t;
            cVar2.h = i4;
            cVar2.c = 0;
            cVar2.a();
            a2(vVar, this.t, a0Var, false);
        }
        this.t.l = null;
    }

    private void z2(RecyclerView.v vVar, c cVar) {
        if (!cVar.a || cVar.m) {
            return;
        }
        int i = cVar.g;
        int i2 = cVar.i;
        if (cVar.f == -1) {
            B2(vVar, i, i2);
        } else {
            C2(vVar, i, i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.a0 a0Var) {
        return V1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int B(RecyclerView.a0 a0Var) {
        return W1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 1) {
            return 0;
        }
        return F2(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void D1(int i) {
        this.A = i;
        this.B = Integer.MIN_VALUE;
        SavedState savedState = this.D;
        if (savedState != null) {
            savedState.b();
        }
        z1();
    }

    boolean D2() {
        return this.u.k() == 0 && this.u.h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int E1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 0) {
            return 0;
        }
        return F2(i, vVar, a0Var);
    }

    int F2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (P() == 0 || i == 0) {
            return 0;
        }
        Z1();
        this.t.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        N2(i2, abs, true, a0Var);
        c cVar = this.t;
        int a2 = cVar.g + a2(vVar, cVar, a0Var, false);
        if (a2 < 0) {
            return 0;
        }
        if (abs > a2) {
            i = i2 * a2;
        }
        this.u.r(-i);
        this.t.k = i;
        return i;
    }

    public void G2(int i, int i2) {
        this.A = i;
        this.B = i2;
        SavedState savedState = this.D;
        if (savedState != null) {
            savedState.b();
        }
        z1();
    }

    public void H2(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        m(null);
        if (i != this.s || this.u == null) {
            n b2 = n.b(this, i);
            this.u = b2;
            this.E.a = b2;
            this.s = i;
            z1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View I(int i) {
        int P = P();
        if (P == 0) {
            return null;
        }
        int m0 = i - m0(O(0));
        if (m0 >= 0 && m0 < P) {
            View O = O(m0);
            if (m0(O) == i) {
                return O;
            }
        }
        return super.I(i);
    }

    public void I2(boolean z) {
        m(null);
        if (z == this.w) {
            return;
        }
        this.w = z;
        z1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.LayoutParams J() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public void J2(boolean z) {
        m(null);
        if (this.y == z) {
            return;
        }
        this.y = z;
        z1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    boolean M1() {
        return (d0() == 1073741824 || u0() == 1073741824 || !v0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.O0(recyclerView, vVar);
        if (this.C) {
            q1(vVar);
            vVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        l lVar = new l(recyclerView.getContext());
        lVar.p(i);
        P1(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View P0(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int X1;
        E2();
        if (P() == 0 || (X1 = X1(i)) == Integer.MIN_VALUE) {
            return null;
        }
        Z1();
        N2(X1, (int) (this.u.n() * 0.33333334f), false, a0Var);
        c cVar = this.t;
        cVar.g = Integer.MIN_VALUE;
        cVar.a = false;
        a2(vVar, cVar, a0Var, true);
        View m2 = X1 == -1 ? m2() : l2();
        View r2 = X1 == -1 ? r2() : q2();
        if (!r2.hasFocusable()) {
            return m2;
        }
        if (m2 == null) {
            return null;
        }
        return r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Q0(AccessibilityEvent accessibilityEvent) {
        super.Q0(accessibilityEvent);
        if (P() > 0) {
            accessibilityEvent.setFromIndex(f2());
            accessibilityEvent.setToIndex(i2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean R1() {
        return this.D == null && this.v == this.y;
    }

    protected void S1(RecyclerView.a0 a0Var, int[] iArr) {
        int i;
        int s2 = s2(a0Var);
        if (this.t.f == -1) {
            i = 0;
        } else {
            i = s2;
            s2 = 0;
        }
        iArr[0] = s2;
        iArr[1] = i;
    }

    void T1(RecyclerView.a0 a0Var, c cVar, RecyclerView.p.c cVar2) {
        int i = cVar.d;
        if (i < 0 || i >= a0Var.b()) {
            return;
        }
        cVar2.a(i, Math.max(0, cVar.g));
    }

    int X1(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.s == 1) ? 1 : Integer.MIN_VALUE : this.s == 0 ? 1 : Integer.MIN_VALUE : this.s == 1 ? -1 : Integer.MIN_VALUE : this.s == 0 ? -1 : Integer.MIN_VALUE : (this.s != 1 && u2()) ? -1 : 1 : (this.s != 1 && u2()) ? 1 : -1;
    }

    c Y1() {
        return new c();
    }

    void Z1() {
        if (this.t == null) {
            this.t = Y1();
        }
    }

    int a2(RecyclerView.v vVar, c cVar, RecyclerView.a0 a0Var, boolean z) {
        int i = cVar.c;
        int i2 = cVar.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                cVar.g = i2 + i;
            }
            z2(vVar, cVar);
        }
        int i3 = cVar.c + cVar.h;
        b bVar = this.F;
        while (true) {
            if ((!cVar.m && i3 <= 0) || !cVar.c(a0Var)) {
                break;
            }
            bVar.a();
            w2(vVar, a0Var, cVar, bVar);
            if (!bVar.b) {
                cVar.b += bVar.a * cVar.f;
                if (!bVar.c || cVar.l != null || !a0Var.e()) {
                    int i4 = cVar.c;
                    int i5 = bVar.a;
                    cVar.c = i4 - i5;
                    i3 -= i5;
                }
                int i6 = cVar.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + bVar.a;
                    cVar.g = i7;
                    int i8 = cVar.c;
                    if (i8 < 0) {
                        cVar.g = i7 + i8;
                    }
                    z2(vVar, cVar);
                }
                if (z && bVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.c;
    }

    public int b2() {
        View k2 = k2(0, P(), true, false);
        if (k2 == null) {
            return -1;
        }
        return m0(k2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF d(int i) {
        if (P() == 0) {
            return null;
        }
        int i2 = (i < m0(O(0))) != this.x ? -1 : 1;
        return this.s == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void d1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int o2;
        int i5;
        View I;
        int g;
        int i6;
        int i7 = -1;
        if (!(this.D == null && this.A == -1) && a0Var.b() == 0) {
            q1(vVar);
            return;
        }
        SavedState savedState = this.D;
        if (savedState != null && savedState.a()) {
            this.A = this.D.m;
        }
        Z1();
        this.t.a = false;
        E2();
        View b0 = b0();
        a aVar = this.E;
        if (!aVar.e || this.A != -1 || this.D != null) {
            aVar.e();
            a aVar2 = this.E;
            aVar2.d = this.x ^ this.y;
            M2(vVar, a0Var, aVar2);
            this.E.e = true;
        } else if (b0 != null && (this.u.g(b0) >= this.u.i() || this.u.d(b0) <= this.u.m())) {
            this.E.c(b0, m0(b0));
        }
        c cVar = this.t;
        cVar.f = cVar.k >= 0 ? 1 : -1;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        S1(a0Var, iArr);
        int max = Math.max(0, this.H[0]) + this.u.m();
        int max2 = Math.max(0, this.H[1]) + this.u.j();
        if (a0Var.e() && (i5 = this.A) != -1 && this.B != Integer.MIN_VALUE && (I = I(i5)) != null) {
            if (this.x) {
                i6 = this.u.i() - this.u.d(I);
                g = this.B;
            } else {
                g = this.u.g(I) - this.u.m();
                i6 = this.B;
            }
            int i8 = i6 - g;
            if (i8 > 0) {
                max += i8;
            } else {
                max2 -= i8;
            }
        }
        a aVar3 = this.E;
        if (!aVar3.d ? !this.x : this.x) {
            i7 = 1;
        }
        y2(vVar, a0Var, aVar3, i7);
        C(vVar);
        this.t.m = D2();
        this.t.j = a0Var.e();
        this.t.i = 0;
        a aVar4 = this.E;
        if (aVar4.d) {
            R2(aVar4);
            c cVar2 = this.t;
            cVar2.h = max;
            a2(vVar, cVar2, a0Var, false);
            c cVar3 = this.t;
            i2 = cVar3.b;
            int i9 = cVar3.d;
            int i10 = cVar3.c;
            if (i10 > 0) {
                max2 += i10;
            }
            P2(this.E);
            c cVar4 = this.t;
            cVar4.h = max2;
            cVar4.d += cVar4.e;
            a2(vVar, cVar4, a0Var, false);
            c cVar5 = this.t;
            i = cVar5.b;
            int i11 = cVar5.c;
            if (i11 > 0) {
                Q2(i9, i2);
                c cVar6 = this.t;
                cVar6.h = i11;
                a2(vVar, cVar6, a0Var, false);
                i2 = this.t.b;
            }
        } else {
            P2(aVar4);
            c cVar7 = this.t;
            cVar7.h = max2;
            a2(vVar, cVar7, a0Var, false);
            c cVar8 = this.t;
            i = cVar8.b;
            int i12 = cVar8.d;
            int i13 = cVar8.c;
            if (i13 > 0) {
                max += i13;
            }
            R2(this.E);
            c cVar9 = this.t;
            cVar9.h = max;
            cVar9.d += cVar9.e;
            a2(vVar, cVar9, a0Var, false);
            c cVar10 = this.t;
            i2 = cVar10.b;
            int i14 = cVar10.c;
            if (i14 > 0) {
                O2(i12, i);
                c cVar11 = this.t;
                cVar11.h = i14;
                a2(vVar, cVar11, a0Var, false);
                i = this.t.b;
            }
        }
        if (P() > 0) {
            if (this.x ^ this.y) {
                int o22 = o2(i, vVar, a0Var, true);
                i3 = i2 + o22;
                i4 = i + o22;
                o2 = p2(i3, vVar, a0Var, false);
            } else {
                int p2 = p2(i2, vVar, a0Var, true);
                i3 = i2 + p2;
                i4 = i + p2;
                o2 = o2(i4, vVar, a0Var, false);
            }
            i2 = i3 + o2;
            i = i4 + o2;
        }
        x2(vVar, a0Var, i2, i);
        if (a0Var.e()) {
            this.E.e();
        } else {
            this.u.s();
        }
        this.v = this.y;
    }

    View d2(boolean z, boolean z2) {
        return this.x ? k2(0, P(), z, z2) : k2(P() - 1, -1, z, z2);
    }

    @Override // androidx.recyclerview.widget.i.h
    public void e(View view, View view2, int i, int i2) {
        m("Cannot drop a view during a scroll or layout calculation");
        Z1();
        E2();
        int m0 = m0(view);
        int m02 = m0(view2);
        char c2 = m0 < m02 ? (char) 1 : (char) 65535;
        if (this.x) {
            if (c2 == 1) {
                G2(m02, this.u.i() - (this.u.g(view2) + this.u.e(view)));
                return;
            } else {
                G2(m02, this.u.i() - this.u.d(view2));
                return;
            }
        }
        if (c2 == 65535) {
            G2(m02, this.u.g(view2));
        } else {
            G2(m02, this.u.d(view2) - this.u.e(view));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void e1(RecyclerView.a0 a0Var) {
        super.e1(a0Var);
        this.D = null;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.E.e();
    }

    View e2(boolean z, boolean z2) {
        return this.x ? k2(P() - 1, -1, z, z2) : k2(0, P(), z, z2);
    }

    public int f2() {
        View k2 = k2(0, P(), false, true);
        if (k2 == null) {
            return -1;
        }
        return m0(k2);
    }

    public int g2() {
        View k2 = k2(P() - 1, -1, true, false);
        if (k2 == null) {
            return -1;
        }
        return m0(k2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void i1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.D = savedState;
            if (this.A != -1) {
                savedState.b();
            }
            z1();
        }
    }

    public int i2() {
        View k2 = k2(P() - 1, -1, false, true);
        if (k2 == null) {
            return -1;
        }
        return m0(k2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable j1() {
        if (this.D != null) {
            return new SavedState(this.D);
        }
        SavedState savedState = new SavedState();
        if (P() <= 0) {
            savedState.b();
            return savedState;
        }
        Z1();
        boolean z = this.v ^ this.x;
        savedState.o = z;
        if (z) {
            View q2 = q2();
            savedState.n = this.u.i() - this.u.d(q2);
            savedState.m = m0(q2);
            return savedState;
        }
        View r2 = r2();
        savedState.m = m0(r2);
        savedState.n = this.u.g(r2) - this.u.m();
        return savedState;
    }

    View j2(int i, int i2) {
        int i3;
        int i4;
        Z1();
        if (i2 <= i && i2 >= i) {
            return O(i);
        }
        if (this.u.g(O(i)) < this.u.m()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.s == 0 ? this.e.a(i, i2, i3, i4) : this.f.a(i, i2, i3, i4);
    }

    View k2(int i, int i2, boolean z, boolean z2) {
        Z1();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        return this.s == 0 ? this.e.a(i, i2, i3, i4) : this.f.a(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void m(String str) {
        if (this.D == null) {
            super.m(str);
        }
    }

    View n2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        Z1();
        int P = P();
        if (z2) {
            i2 = P() - 1;
            i = -1;
            i3 = -1;
        } else {
            i = P;
            i2 = 0;
            i3 = 1;
        }
        int b2 = a0Var.b();
        int m = this.u.m();
        int i4 = this.u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i2 != i) {
            View O = O(i2);
            int m0 = m0(O);
            int g = this.u.g(O);
            int d = this.u.d(O);
            if (m0 >= 0 && m0 < b2) {
                if (!((RecyclerView.LayoutParams) O.getLayoutParams()).c()) {
                    boolean z3 = d <= m && g < m;
                    boolean z4 = g >= i4 && d > i4;
                    if (!z3 && !z4) {
                        return O;
                    }
                    if (z) {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = O;
                        }
                        view2 = O;
                    } else {
                        if (!z3) {
                            if (view != null) {
                            }
                            view = O;
                        }
                        view2 = O;
                    }
                } else if (view3 == null) {
                    view3 = O;
                }
            }
            i2 += i3;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean q() {
        return this.s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean r() {
        return this.s == 1;
    }

    protected int s2(RecyclerView.a0 a0Var) {
        if (a0Var.d()) {
            return this.u.n();
        }
        return 0;
    }

    public int t2() {
        return this.s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void u(int i, int i2, RecyclerView.a0 a0Var, RecyclerView.p.c cVar) {
        if (this.s != 0) {
            i = i2;
        }
        if (P() == 0 || i == 0) {
            return;
        }
        Z1();
        N2(i > 0 ? 1 : -1, Math.abs(i), true, a0Var);
        T1(a0Var, this.t, cVar);
    }

    protected boolean u2() {
        return e0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void v(int i, RecyclerView.p.c cVar) {
        boolean z;
        int i2;
        SavedState savedState = this.D;
        if (savedState == null || !savedState.a()) {
            E2();
            z = this.x;
            i2 = this.A;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.D;
            z = savedState2.o;
            i2 = savedState2.m;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.G && i2 >= 0 && i2 < i; i4++) {
            cVar.a(i2, 0);
            i2 += i3;
        }
    }

    public boolean v2() {
        return this.z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.a0 a0Var) {
        return U1(a0Var);
    }

    void w2(RecyclerView.v vVar, RecyclerView.a0 a0Var, c cVar, b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int j0;
        int f;
        int i5;
        int i6;
        View d = cVar.d(vVar);
        if (d == null) {
            bVar.b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) d.getLayoutParams();
        if (cVar.l == null) {
            if (this.x == (cVar.f == -1)) {
                j(d);
            } else {
                k(d, 0);
            }
        } else {
            if (this.x == (cVar.f == -1)) {
                h(d);
            } else {
                i(d, 0);
            }
        }
        G0(d, 0, 0);
        bVar.a = this.u.e(d);
        if (this.s == 1) {
            if (u2()) {
                f = t0() - k0();
                j0 = f - this.u.f(d);
            } else {
                j0 = j0();
                f = this.u.f(d) + j0;
            }
            if (cVar.f == -1) {
                i6 = cVar.b;
                i5 = i6 - bVar.a;
            } else {
                i5 = cVar.b;
                i6 = bVar.a + i5;
            }
            int i7 = j0;
            i4 = i5;
            i3 = i7;
            i2 = i6;
            i = f;
        } else {
            int l0 = l0();
            int f2 = this.u.f(d) + l0;
            if (cVar.f == -1) {
                int i8 = cVar.b;
                i3 = i8 - bVar.a;
                i = i8;
                i2 = f2;
            } else {
                int i9 = cVar.b;
                i = bVar.a + i9;
                i2 = f2;
                i3 = i9;
            }
            i4 = l0;
        }
        F0(d, i3, i4, i, i2);
        if (layoutParams.c() || layoutParams.b()) {
            bVar.c = true;
        }
        bVar.d = d.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.a0 a0Var) {
        return V1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean x0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y(RecyclerView.a0 a0Var) {
        return W1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.a0 a0Var) {
        return U1(a0Var);
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.s = 1;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        H2(i);
        I2(z);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.s = 1;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        RecyclerView.p.d n0 = RecyclerView.p.n0(context, attributeSet, i, i2);
        H2(n0.a);
        I2(n0.c);
        J2(n0.d);
    }

    void y2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar, int i) {
    }
}
