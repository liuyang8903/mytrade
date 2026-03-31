package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import defpackage.ai0;
import defpackage.cb2;
import defpackage.gb2;
import defpackage.lb2;
import defpackage.tb2;
import defpackage.wz2;
import defpackage.xi1;
import defpackage.y92;
import defpackage.z03;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class BadgeState {
    private final State a;
    private final State b;
    final float c;
    final float d;
    final float e;
    final float f;
    final float g;
    final float h;
    final int i;
    final int j;
    int k;
    int l;

    BadgeState(Context context, int i, int i2, int i3, State state) {
        Locale locale;
        Locale.Category category;
        State state2 = new State();
        this.b = state2;
        state = state == null ? new State() : state;
        if (i != 0) {
            state.m = i;
        }
        TypedArray a = a(context, state.m, i2, i3);
        Resources resources = context.getResources();
        this.c = a.getDimensionPixelSize(tb2.v, -1);
        this.i = context.getResources().getDimensionPixelSize(y92.s0);
        this.j = context.getResources().getDimensionPixelSize(y92.u0);
        this.d = a.getDimensionPixelSize(tb2.F, -1);
        int i4 = tb2.D;
        int i5 = y92.z;
        this.e = a.getDimension(i4, resources.getDimension(i5));
        int i6 = tb2.I;
        int i7 = y92.A;
        this.g = a.getDimension(i6, resources.getDimension(i7));
        this.f = a.getDimension(tb2.u, resources.getDimension(i5));
        this.h = a.getDimension(tb2.E, resources.getDimension(i7));
        boolean z = true;
        this.k = a.getInt(tb2.P, 1);
        this.l = a.getInt(tb2.s, 0);
        state2.u = state.u == -2 ? 255 : state.u;
        if (state.w != -2) {
            state2.w = state.w;
        } else {
            int i8 = tb2.O;
            if (a.hasValue(i8)) {
                state2.w = a.getInt(i8, 0);
            } else {
                state2.w = -1;
            }
        }
        if (state.v != null) {
            state2.v = state.v;
        } else {
            int i9 = tb2.y;
            if (a.hasValue(i9)) {
                state2.v = a.getString(i9);
            }
        }
        state2.A = state.A;
        state2.B = state.B == null ? context.getString(gb2.o) : state.B;
        state2.C = state.C == 0 ? cb2.a : state.C;
        state2.D = state.D == 0 ? gb2.v : state.D;
        if (state.F != null && !state.F.booleanValue()) {
            z = false;
        }
        state2.F = Boolean.valueOf(z);
        state2.x = state.x == -2 ? a.getInt(tb2.M, -2) : state.x;
        state2.y = state.y == -2 ? a.getInt(tb2.N, -2) : state.y;
        state2.q = Integer.valueOf(state.q == null ? a.getResourceId(tb2.w, lb2.c) : state.q.intValue());
        state2.r = Integer.valueOf(state.r == null ? a.getResourceId(tb2.x, 0) : state.r.intValue());
        state2.s = Integer.valueOf(state.s == null ? a.getResourceId(tb2.G, lb2.c) : state.s.intValue());
        state2.t = Integer.valueOf(state.t == null ? a.getResourceId(tb2.H, 0) : state.t.intValue());
        state2.n = Integer.valueOf(state.n == null ? H(context, a, tb2.r) : state.n.intValue());
        state2.p = Integer.valueOf(state.p == null ? a.getResourceId(tb2.z, lb2.f) : state.p.intValue());
        if (state.o != null) {
            state2.o = state.o;
        } else {
            int i10 = tb2.A;
            if (a.hasValue(i10)) {
                state2.o = Integer.valueOf(H(context, a, i10));
            } else {
                state2.o = Integer.valueOf(new wz2(context, state2.p.intValue()).j().getDefaultColor());
            }
        }
        state2.E = Integer.valueOf(state.E == null ? a.getInt(tb2.t, 8388661) : state.E.intValue());
        state2.G = Integer.valueOf(state.G == null ? a.getDimensionPixelSize(tb2.C, resources.getDimensionPixelSize(y92.t0)) : state.G.intValue());
        state2.H = Integer.valueOf(state.H == null ? a.getDimensionPixelSize(tb2.B, resources.getDimensionPixelSize(y92.B)) : state.H.intValue());
        state2.I = Integer.valueOf(state.I == null ? a.getDimensionPixelOffset(tb2.J, 0) : state.I.intValue());
        state2.J = Integer.valueOf(state.J == null ? a.getDimensionPixelOffset(tb2.Q, 0) : state.J.intValue());
        state2.K = Integer.valueOf(state.K == null ? a.getDimensionPixelOffset(tb2.K, state2.I.intValue()) : state.K.intValue());
        state2.L = Integer.valueOf(state.L == null ? a.getDimensionPixelOffset(tb2.R, state2.J.intValue()) : state.L.intValue());
        state2.O = Integer.valueOf(state.O == null ? a.getDimensionPixelOffset(tb2.L, 0) : state.O.intValue());
        state2.M = Integer.valueOf(state.M == null ? 0 : state.M.intValue());
        state2.N = Integer.valueOf(state.N == null ? 0 : state.N.intValue());
        state2.P = Boolean.valueOf(state.P == null ? a.getBoolean(tb2.q, false) : state.P.booleanValue());
        a.recycle();
        if (state.z == null) {
            if (Build.VERSION.SDK_INT >= 24) {
                category = Locale.Category.FORMAT;
                locale = Locale.getDefault(category);
            } else {
                locale = Locale.getDefault();
            }
            state2.z = locale;
        } else {
            state2.z = state.z;
        }
        this.a = state;
    }

    private static int H(Context context, TypedArray typedArray, int i) {
        return xi1.a(context, typedArray, i).getDefaultColor();
    }

    private TypedArray a(Context context, int i, int i2, int i3) {
        AttributeSet attributeSet;
        int i4;
        if (i != 0) {
            attributeSet = ai0.k(context, i, "badge");
            i4 = attributeSet.getStyleAttribute();
        } else {
            attributeSet = null;
            i4 = 0;
        }
        return z03.i(context, attributeSet, tb2.p, i2, i4 == 0 ? i3 : i4, new int[0]);
    }

    int A() {
        return this.b.p.intValue();
    }

    int B() {
        return this.b.L.intValue();
    }

    int C() {
        return this.b.J.intValue();
    }

    boolean D() {
        return this.b.w != -1;
    }

    boolean E() {
        return this.b.v != null;
    }

    boolean F() {
        return this.b.P.booleanValue();
    }

    boolean G() {
        return this.b.F.booleanValue();
    }

    void I(int i) {
        this.a.u = i;
        this.b.u = i;
    }

    int b() {
        return this.b.M.intValue();
    }

    int c() {
        return this.b.N.intValue();
    }

    int d() {
        return this.b.u;
    }

    int e() {
        return this.b.n.intValue();
    }

    int f() {
        return this.b.E.intValue();
    }

    int g() {
        return this.b.G.intValue();
    }

    int h() {
        return this.b.r.intValue();
    }

    int i() {
        return this.b.q.intValue();
    }

    int j() {
        return this.b.o.intValue();
    }

    int k() {
        return this.b.H.intValue();
    }

    int l() {
        return this.b.t.intValue();
    }

    int m() {
        return this.b.s.intValue();
    }

    int n() {
        return this.b.D;
    }

    CharSequence o() {
        return this.b.A;
    }

    CharSequence p() {
        return this.b.B;
    }

    int q() {
        return this.b.C;
    }

    int r() {
        return this.b.K.intValue();
    }

    int s() {
        return this.b.I.intValue();
    }

    int t() {
        return this.b.O.intValue();
    }

    int u() {
        return this.b.x;
    }

    int v() {
        return this.b.y;
    }

    int w() {
        return this.b.w;
    }

    Locale x() {
        return this.b.z;
    }

    State y() {
        return this.a;
    }

    String z() {
        return this.b.v;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new a();
        private CharSequence A;
        private CharSequence B;
        private int C;
        private int D;
        private Integer E;
        private Boolean F;
        private Integer G;
        private Integer H;
        private Integer I;
        private Integer J;
        private Integer K;
        private Integer L;
        private Integer M;
        private Integer N;
        private Integer O;
        private Boolean P;
        private Integer Q;
        private int m;
        private Integer n;
        private Integer o;
        private Integer p;
        private Integer q;
        private Integer r;
        private Integer s;
        private Integer t;
        private int u;
        private String v;
        private int w;
        private int x;
        private int y;
        private Locale z;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(Parcel parcel) {
                return new State(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i) {
                return new State[i];
            }
        }

        public State() {
            this.u = 255;
            this.w = -2;
            this.x = -2;
            this.y = -2;
            this.F = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.m);
            parcel.writeSerializable(this.n);
            parcel.writeSerializable(this.o);
            parcel.writeSerializable(this.p);
            parcel.writeSerializable(this.q);
            parcel.writeSerializable(this.r);
            parcel.writeSerializable(this.s);
            parcel.writeSerializable(this.t);
            parcel.writeInt(this.u);
            parcel.writeString(this.v);
            parcel.writeInt(this.w);
            parcel.writeInt(this.x);
            parcel.writeInt(this.y);
            CharSequence charSequence = this.A;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.B;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.C);
            parcel.writeSerializable(this.E);
            parcel.writeSerializable(this.G);
            parcel.writeSerializable(this.H);
            parcel.writeSerializable(this.I);
            parcel.writeSerializable(this.J);
            parcel.writeSerializable(this.K);
            parcel.writeSerializable(this.L);
            parcel.writeSerializable(this.O);
            parcel.writeSerializable(this.M);
            parcel.writeSerializable(this.N);
            parcel.writeSerializable(this.F);
            parcel.writeSerializable(this.z);
            parcel.writeSerializable(this.P);
            parcel.writeSerializable(this.Q);
        }

        State(Parcel parcel) {
            this.u = 255;
            this.w = -2;
            this.x = -2;
            this.y = -2;
            this.F = Boolean.TRUE;
            this.m = parcel.readInt();
            this.n = (Integer) parcel.readSerializable();
            this.o = (Integer) parcel.readSerializable();
            this.p = (Integer) parcel.readSerializable();
            this.q = (Integer) parcel.readSerializable();
            this.r = (Integer) parcel.readSerializable();
            this.s = (Integer) parcel.readSerializable();
            this.t = (Integer) parcel.readSerializable();
            this.u = parcel.readInt();
            this.v = parcel.readString();
            this.w = parcel.readInt();
            this.x = parcel.readInt();
            this.y = parcel.readInt();
            this.A = parcel.readString();
            this.B = parcel.readString();
            this.C = parcel.readInt();
            this.E = (Integer) parcel.readSerializable();
            this.G = (Integer) parcel.readSerializable();
            this.H = (Integer) parcel.readSerializable();
            this.I = (Integer) parcel.readSerializable();
            this.J = (Integer) parcel.readSerializable();
            this.K = (Integer) parcel.readSerializable();
            this.L = (Integer) parcel.readSerializable();
            this.O = (Integer) parcel.readSerializable();
            this.M = (Integer) parcel.readSerializable();
            this.N = (Integer) parcel.readSerializable();
            this.F = (Boolean) parcel.readSerializable();
            this.z = (Locale) parcel.readSerializable();
            this.P = (Boolean) parcel.readSerializable();
            this.Q = (Integer) parcel.readSerializable();
        }
    }
}
