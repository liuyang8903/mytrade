package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import defpackage.a81;
import defpackage.f3;
import defpackage.fi1;
import defpackage.fy2;
import defpackage.gi1;
import defpackage.gy2;
import defpackage.h3;
import defpackage.i3;
import defpackage.is0;
import defpackage.j3;
import defpackage.p61;
import defpackage.p82;
import defpackage.q51;
import defpackage.qe2;
import defpackage.r82;
import defpackage.t3;
import defpackage.tq0;
import defpackage.ty2;
import defpackage.u3;
import defpackage.u82;
import defpackage.v3;
import defpackage.vy2;
import defpackage.wy2;
import defpackage.yp0;
import defpackage.z80;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, p61, gy2, androidx.lifecycle.g, u82, i3 {
    static final Object o0 = new Object();
    boolean A;
    boolean B;
    boolean C;
    boolean D;
    int E;
    FragmentManager F;
    androidx.fragment.app.j G;
    Fragment I;
    int J;
    int K;
    String L;
    boolean M;
    boolean N;
    boolean O;
    boolean P;
    boolean Q;
    private boolean S;
    ViewGroup T;
    View U;
    boolean V;
    j X;
    Handler Y;
    boolean a0;
    LayoutInflater b0;
    boolean c0;
    public String d0;
    androidx.lifecycle.n f0;
    u g0;
    f0.c i0;
    r82 j0;
    private int k0;
    Bundle n;
    SparseArray o;
    Bundle p;
    Boolean q;
    Bundle s;
    Fragment t;
    int v;
    boolean x;
    boolean y;
    boolean z;
    int m = -1;
    String r = UUID.randomUUID().toString();
    String u = null;
    private Boolean w = null;
    FragmentManager H = new androidx.fragment.app.m();
    boolean R = true;
    boolean W = true;
    Runnable Z = new b();
    i.b e0 = i.b.q;
    gi1 h0 = new gi1();
    private final AtomicInteger l0 = new AtomicInteger();
    private final ArrayList m0 = new ArrayList();
    private final m n0 = new c();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        final Bundle m;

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
            Bundle readBundle = parcel.readBundle();
            this.m = readBundle;
            if (classLoader == null || readBundle == null) {
                return;
            }
            readBundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.m);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends t3 {
        final /* synthetic */ AtomicReference a;
        final /* synthetic */ j3 b;

        a(AtomicReference atomicReference, j3 j3Var) {
            this.a = atomicReference;
            this.b = j3Var;
        }

        @Override // defpackage.t3
        public void b(Object obj, f3 f3Var) {
            t3 t3Var = (t3) this.a.get();
            if (t3Var == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            t3Var.b(obj, f3Var);
        }

        @Override // defpackage.t3
        public void c() {
            t3 t3Var = (t3) this.a.getAndSet(null);
            if (t3Var != null) {
                t3Var.c();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.i2();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends m {
        c() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.m
        void a() {
            Fragment.this.j0.c();
            androidx.lifecycle.a0.c(Fragment.this);
            Bundle bundle = Fragment.this.n;
            Fragment.this.j0.d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.z(false);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements Runnable {
        final /* synthetic */ y m;

        e(y yVar) {
            this.m = yVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m.k();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f extends yp0 {
        f() {
        }

        @Override // defpackage.yp0
        public View d(int i) {
            View view = Fragment.this.U;
            if (view != null) {
                return view.findViewById(i);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // defpackage.yp0
        public boolean e() {
            return Fragment.this.U != null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class g implements androidx.lifecycle.l {
        g() {
        }

        @Override // androidx.lifecycle.l
        public void b(p61 p61Var, i.a aVar) {
            View view;
            if (aVar != i.a.ON_STOP || (view = Fragment.this.U) == null) {
                return;
            }
            k.a(view);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class h implements is0 {
        h() {
        }

        @Override // defpackage.is0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public u3 apply(Void r3) {
            Fragment fragment = Fragment.this;
            Object obj = fragment.G;
            return obj instanceof v3 ? ((v3) obj).n() : fragment.Q1().n();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class i extends m {
        final /* synthetic */ is0 a;
        final /* synthetic */ AtomicReference b;
        final /* synthetic */ j3 c;
        final /* synthetic */ h3 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(is0 is0Var, AtomicReference atomicReference, j3 j3Var, h3 h3Var) {
            super(null);
            this.a = is0Var;
            this.b = atomicReference;
            this.c = j3Var;
            this.d = h3Var;
        }

        @Override // androidx.fragment.app.Fragment.m
        void a() {
            String G = Fragment.this.G();
            this.b.set(((u3) this.a.apply(null)).j(G, Fragment.this, this.c, this.d));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class j {
        View a;
        boolean b;
        int c;
        int d;
        int e;
        int f;
        int g;
        ArrayList h;
        ArrayList i;
        Object j = null;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Boolean p;
        Boolean q;
        float r;
        View s;
        boolean t;

        j() {
            Object obj = Fragment.o0;
            this.k = obj;
            this.l = null;
            this.m = obj;
            this.n = null;
            this.o = obj;
            this.r = 1.0f;
            this.s = null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class k {
        static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class l extends RuntimeException {
        public l(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static abstract class m {
        private m() {
        }

        abstract void a();

        /* synthetic */ m(b bVar) {
            this();
        }
    }

    public Fragment() {
        v0();
    }

    private j C() {
        if (this.X == null) {
            this.X = new j();
        }
        return this.X;
    }

    private t3 N1(j3 j3Var, is0 is0Var, h3 h3Var) {
        if (this.m <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            P1(new i(is0Var, atomicReference, j3Var, h3Var));
            return new a(atomicReference, j3Var);
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    private void P1(m mVar) {
        if (this.m >= 0) {
            mVar.a();
        } else {
            this.m0.add(mVar);
        }
    }

    private void U1() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.U != null) {
            Bundle bundle = this.n;
            V1(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.n = null;
    }

    private int Z() {
        i.b bVar = this.e0;
        return (bVar == i.b.n || this.I == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.I.Z());
    }

    private Fragment r0(boolean z) {
        String str;
        if (z) {
            tq0.h(this);
        }
        Fragment fragment = this.t;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.F;
        if (fragmentManager == null || (str = this.u) == null) {
            return null;
        }
        return fragmentManager.e0(str);
    }

    private void v0() {
        this.f0 = new androidx.lifecycle.n(this);
        this.j0 = r82.a(this);
        this.i0 = null;
        if (this.m0.contains(this.n0)) {
            return;
        }
        P1(this.n0);
    }

    public static Fragment x0(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) androidx.fragment.app.i.d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.X1(bundle);
            return fragment;
        } catch (IllegalAccessException e2) {
            throw new l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (InstantiationException e3) {
            throw new l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e3);
        } catch (NoSuchMethodException e4) {
            throw new l("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e4);
        } catch (InvocationTargetException e5) {
            throw new l("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e5);
        }
    }

    public static /* synthetic */ void y(Fragment fragment) {
        fragment.g0.e(fragment.p);
        fragment.p = null;
    }

    yp0 A() {
        return new f();
    }

    public final boolean A0() {
        if (this.M) {
            return true;
        }
        FragmentManager fragmentManager = this.F;
        return fragmentManager != null && fragmentManager.M0(this.I);
    }

    void A1() {
        onLowMemory();
    }

    public void B(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.J));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.K));
        printWriter.print(" mTag=");
        printWriter.println(this.L);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.m);
        printWriter.print(" mWho=");
        printWriter.print(this.r);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.E);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.x);
        printWriter.print(" mRemoving=");
        printWriter.print(this.y);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.A);
        printWriter.print(" mInLayout=");
        printWriter.println(this.B);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.M);
        printWriter.print(" mDetached=");
        printWriter.print(this.N);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.R);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.Q);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.O);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.W);
        if (this.F != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.F);
        }
        if (this.G != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.G);
        }
        if (this.I != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.I);
        }
        if (this.s != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.s);
        }
        if (this.n != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.n);
        }
        if (this.o != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.o);
        }
        if (this.p != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.p);
        }
        Fragment r0 = r0(false);
        if (r0 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(r0);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.v);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(d0());
        if (O() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(O());
        }
        if (R() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(R());
        }
        if (e0() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(e0());
        }
        if (f0() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(f0());
        }
        if (this.T != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.T);
        }
        if (this.U != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.U);
        }
        if (K() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(K());
        }
        if (N() != null) {
            a81.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.H + ":");
        this.H.V(str + "  ", fileDescriptor, printWriter, strArr);
    }

    final boolean B0() {
        return this.E > 0;
    }

    void B1(boolean z) {
        b1(z);
    }

    public final boolean C0() {
        if (!this.R) {
            return false;
        }
        FragmentManager fragmentManager = this.F;
        return fragmentManager == null || fragmentManager.N0(this.I);
    }

    boolean C1(MenuItem menuItem) {
        if (this.M) {
            return false;
        }
        if (this.Q && this.R && c1(menuItem)) {
            return true;
        }
        return this.H.I(menuItem);
    }

    @Override // defpackage.i3
    public final t3 D(j3 j3Var, h3 h3Var) {
        return N1(j3Var, new h(), h3Var);
    }

    boolean D0() {
        j jVar = this.X;
        if (jVar == null) {
            return false;
        }
        return jVar.t;
    }

    void D1(Menu menu) {
        if (this.M) {
            return;
        }
        if (this.Q && this.R) {
            d1(menu);
        }
        this.H.J(menu);
    }

    @Override // defpackage.p61
    public androidx.lifecycle.i E() {
        return this.f0;
    }

    public final boolean E0() {
        return this.y;
    }

    void E1() {
        this.H.L();
        if (this.U != null) {
            this.g0.a(i.a.ON_PAUSE);
        }
        this.f0.i(i.a.ON_PAUSE);
        this.m = 6;
        this.S = false;
        e1();
        if (this.S) {
            return;
        }
        throw new a0("Fragment " + this + " did not call through to super.onPause()");
    }

    Fragment F(String str) {
        return str.equals(this.r) ? this : this.H.i0(str);
    }

    public final boolean F0() {
        FragmentManager fragmentManager = this.F;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.Q0();
    }

    void F1(boolean z) {
        f1(z);
    }

    String G() {
        return "fragment_" + this.r + "_rq#" + this.l0.getAndIncrement();
    }

    public final boolean G0() {
        View view;
        return (!y0() || A0() || (view = this.U) == null || view.getWindowToken() == null || this.U.getVisibility() != 0) ? false : true;
    }

    boolean G1(Menu menu) {
        boolean z = false;
        if (this.M) {
            return false;
        }
        if (this.Q && this.R) {
            g1(menu);
            z = true;
        }
        return this.H.N(menu) | z;
    }

    public final FragmentActivity H() {
        androidx.fragment.app.j jVar = this.G;
        if (jVar == null) {
            return null;
        }
        return (FragmentActivity) jVar.g();
    }

    void H0() {
        this.H.T0();
    }

    void H1() {
        boolean O0 = this.F.O0(this);
        Boolean bool = this.w;
        if (bool == null || bool.booleanValue() != O0) {
            this.w = Boolean.valueOf(O0);
            h1(O0);
            this.H.O();
        }
    }

    public boolean I() {
        Boolean bool;
        j jVar = this.X;
        if (jVar == null || (bool = jVar.q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void I0(Bundle bundle) {
        this.S = true;
    }

    void I1() {
        this.H.T0();
        this.H.Z(true);
        this.m = 7;
        this.S = false;
        j1();
        if (!this.S) {
            throw new a0("Fragment " + this + " did not call through to super.onResume()");
        }
        androidx.lifecycle.n nVar = this.f0;
        i.a aVar = i.a.ON_RESUME;
        nVar.i(aVar);
        if (this.U != null) {
            this.g0.a(aVar);
        }
        this.H.P();
    }

    public boolean J() {
        Boolean bool;
        j jVar = this.X;
        if (jVar == null || (bool = jVar.p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void J0(int i2, int i3, Intent intent) {
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i2 + " resultCode: " + i3 + " data: " + intent);
        }
    }

    void J1(Bundle bundle) {
        k1(bundle);
    }

    View K() {
        j jVar = this.X;
        if (jVar == null) {
            return null;
        }
        return jVar.a;
    }

    public void K0(Activity activity) {
        this.S = true;
    }

    void K1() {
        this.H.T0();
        this.H.Z(true);
        this.m = 5;
        this.S = false;
        l1();
        if (!this.S) {
            throw new a0("Fragment " + this + " did not call through to super.onStart()");
        }
        androidx.lifecycle.n nVar = this.f0;
        i.a aVar = i.a.ON_START;
        nVar.i(aVar);
        if (this.U != null) {
            this.g0.a(aVar);
        }
        this.H.Q();
    }

    public final Bundle L() {
        return this.s;
    }

    public void L0(Context context) {
        this.S = true;
        androidx.fragment.app.j jVar = this.G;
        Activity g2 = jVar == null ? null : jVar.g();
        if (g2 != null) {
            this.S = false;
            K0(g2);
        }
    }

    void L1() {
        this.H.S();
        if (this.U != null) {
            this.g0.a(i.a.ON_STOP);
        }
        this.f0.i(i.a.ON_STOP);
        this.m = 4;
        this.S = false;
        m1();
        if (this.S) {
            return;
        }
        throw new a0("Fragment " + this + " did not call through to super.onStop()");
    }

    public final FragmentManager M() {
        if (this.G != null) {
            return this.H;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    void M1() {
        Bundle bundle = this.n;
        n1(this.U, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.H.T();
    }

    public Context N() {
        androidx.fragment.app.j jVar = this.G;
        if (jVar == null) {
            return null;
        }
        return jVar.h();
    }

    public boolean N0(MenuItem menuItem) {
        return false;
    }

    int O() {
        j jVar = this.X;
        if (jVar == null) {
            return 0;
        }
        return jVar.c;
    }

    public void O0(Bundle bundle) {
        this.S = true;
        T1();
        if (this.H.P0(1)) {
            return;
        }
        this.H.A();
    }

    public void O1(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    public Object P() {
        j jVar = this.X;
        if (jVar == null) {
            return null;
        }
        return jVar.j;
    }

    public Animation P0(int i2, boolean z, int i3) {
        return null;
    }

    qe2 Q() {
        j jVar = this.X;
        if (jVar == null) {
            return null;
        }
        jVar.getClass();
        return null;
    }

    public Animator Q0(int i2, boolean z, int i3) {
        return null;
    }

    public final FragmentActivity Q1() {
        FragmentActivity H = H();
        if (H != null) {
            return H;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    int R() {
        j jVar = this.X;
        if (jVar == null) {
            return 0;
        }
        return jVar.d;
    }

    public final Context R1() {
        Context N = N();
        if (N != null) {
            return N;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public Object S() {
        j jVar = this.X;
        if (jVar == null) {
            return null;
        }
        return jVar.l;
    }

    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2 = this.k0;
        if (i2 != 0) {
            return layoutInflater.inflate(i2, viewGroup, false);
        }
        return null;
    }

    public final View S1() {
        View s0 = s0();
        if (s0 != null) {
            return s0;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    qe2 T() {
        j jVar = this.X;
        if (jVar == null) {
            return null;
        }
        jVar.getClass();
        return null;
    }

    public void T0() {
        this.S = true;
    }

    void T1() {
        Bundle bundle;
        Bundle bundle2 = this.n;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.H.h1(bundle);
        this.H.A();
    }

    View U() {
        j jVar = this.X;
        if (jVar == null) {
            return null;
        }
        return jVar.s;
    }

    public final Object V() {
        androidx.fragment.app.j jVar = this.G;
        if (jVar == null) {
            return null;
        }
        return jVar.p();
    }

    public void V0() {
        this.S = true;
    }

    final void V1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.o;
        if (sparseArray != null) {
            this.U.restoreHierarchyState(sparseArray);
            this.o = null;
        }
        this.S = false;
        o1(bundle);
        if (this.S) {
            if (this.U != null) {
                this.g0.a(i.a.ON_CREATE);
            }
        } else {
            throw new a0("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    public final int W() {
        return this.J;
    }

    public void W0() {
        this.S = true;
    }

    void W1(int i2, int i3, int i4, int i5) {
        if (this.X == null && i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            return;
        }
        C().c = i2;
        C().d = i3;
        C().e = i4;
        C().f = i5;
    }

    public final LayoutInflater X() {
        LayoutInflater layoutInflater = this.b0;
        return layoutInflater == null ? z1(null) : layoutInflater;
    }

    public LayoutInflater X0(Bundle bundle) {
        return Y(bundle);
    }

    public void X1(Bundle bundle) {
        if (this.F != null && F0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.s = bundle;
    }

    public LayoutInflater Y(Bundle bundle) {
        androidx.fragment.app.j jVar = this.G;
        if (jVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater q = jVar.q();
        q51.a(q, this.H.x0());
        return q;
    }

    void Y1(View view) {
        C().s = view;
    }

    public void Z0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.S = true;
    }

    public void Z1(boolean z) {
        if (this.Q != z) {
            this.Q = z;
            if (!y0() || A0()) {
                return;
            }
            this.G.v();
        }
    }

    int a0() {
        j jVar = this.X;
        if (jVar == null) {
            return 0;
        }
        return jVar.g;
    }

    public void a1(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.S = true;
        androidx.fragment.app.j jVar = this.G;
        Activity g2 = jVar == null ? null : jVar.g();
        if (g2 != null) {
            this.S = false;
            Z0(g2, attributeSet, bundle);
        }
    }

    void a2(int i2) {
        if (this.X == null && i2 == 0) {
            return;
        }
        C();
        this.X.g = i2;
    }

    public final Fragment b0() {
        return this.I;
    }

    void b2(boolean z) {
        if (this.X == null) {
            return;
        }
        C().b = z;
    }

    public final FragmentManager c0() {
        FragmentManager fragmentManager = this.F;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public boolean c1(MenuItem menuItem) {
        return false;
    }

    void c2(float f2) {
        C().r = f2;
    }

    boolean d0() {
        j jVar = this.X;
        if (jVar == null) {
            return false;
        }
        return jVar.b;
    }

    void d2(ArrayList arrayList, ArrayList arrayList2) {
        C();
        j jVar = this.X;
        jVar.h = arrayList;
        jVar.i = arrayList2;
    }

    int e0() {
        j jVar = this.X;
        if (jVar == null) {
            return 0;
        }
        return jVar.e;
    }

    public void e1() {
        this.S = true;
    }

    public boolean e2(String str) {
        androidx.fragment.app.j jVar = this.G;
        if (jVar != null) {
            return jVar.s(str);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    int f0() {
        j jVar = this.X;
        if (jVar == null) {
            return 0;
        }
        return jVar.f;
    }

    public void f2(Intent intent) {
        g2(intent, null);
    }

    float g0() {
        j jVar = this.X;
        if (jVar == null) {
            return 1.0f;
        }
        return jVar.r;
    }

    public void g2(Intent intent, Bundle bundle) {
        androidx.fragment.app.j jVar = this.G;
        if (jVar != null) {
            jVar.t(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public Object h0() {
        j jVar = this.X;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.m;
        return obj == o0 ? S() : obj;
    }

    public void h2(Intent intent, int i2, Bundle bundle) {
        if (this.G != null) {
            c0().R0(this, intent, i2, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // androidx.lifecycle.g
    public f0.c i() {
        Application application;
        if (this.F == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.i0 == null) {
            Context applicationContext = R1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && FragmentManager.J0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + R1().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.i0 = new b0(application, this, L());
        }
        return this.i0;
    }

    public final Resources i0() {
        return R1().getResources();
    }

    public void i2() {
        if (this.X == null || !C().t) {
            return;
        }
        if (this.G == null) {
            C().t = false;
        } else if (Looper.myLooper() != this.G.i().getLooper()) {
            this.G.i().postAtFrontOfQueue(new d());
        } else {
            z(true);
        }
    }

    @Override // androidx.lifecycle.g
    public z80 j() {
        Application application;
        Context applicationContext = R1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.J0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + R1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        fi1 fi1Var = new fi1();
        if (application != null) {
            fi1Var.c(f0.a.g, application);
        }
        fi1Var.c(androidx.lifecycle.a0.a, this);
        fi1Var.c(androidx.lifecycle.a0.b, this);
        if (L() != null) {
            fi1Var.c(androidx.lifecycle.a0.c, L());
        }
        return fi1Var;
    }

    public Object j0() {
        j jVar = this.X;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.k;
        return obj == o0 ? P() : obj;
    }

    public void j1() {
        this.S = true;
    }

    public void j2(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    public Object k0() {
        j jVar = this.X;
        if (jVar == null) {
            return null;
        }
        return jVar.n;
    }

    public Object l0() {
        j jVar = this.X;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.o;
        return obj == o0 ? k0() : obj;
    }

    public void l1() {
        this.S = true;
    }

    ArrayList m0() {
        ArrayList arrayList;
        j jVar = this.X;
        return (jVar == null || (arrayList = jVar.h) == null) ? new ArrayList() : arrayList;
    }

    public void m1() {
        this.S = true;
    }

    ArrayList n0() {
        ArrayList arrayList;
        j jVar = this.X;
        return (jVar == null || (arrayList = jVar.i) == null) ? new ArrayList() : arrayList;
    }

    public final String o0(int i2) {
        return i0().getString(i2);
    }

    public void o1(Bundle bundle) {
        this.S = true;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.S = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Q1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.S = true;
    }

    public final String p0(int i2, Object... objArr) {
        return i0().getString(i2, objArr);
    }

    void p1(Bundle bundle) {
        this.H.T0();
        this.m = 3;
        this.S = false;
        I0(bundle);
        if (this.S) {
            U1();
            this.H.w();
        } else {
            throw new a0("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    public final String q0() {
        return this.L;
    }

    void q1() {
        ArrayList arrayList = this.m0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((m) obj).a();
        }
        this.m0.clear();
        this.H.l(this.G, A(), this);
        this.m = 0;
        this.S = false;
        L0(this.G.h());
        if (this.S) {
            this.F.G(this);
            this.H.x();
        } else {
            throw new a0("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    @Override // defpackage.gy2
    public fy2 r() {
        if (this.F == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (Z() != i.b.n.ordinal()) {
            return this.F.E0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    void r1(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public View s0() {
        return this.U;
    }

    boolean s1(MenuItem menuItem) {
        if (this.M) {
            return false;
        }
        if (N0(menuItem)) {
            return true;
        }
        return this.H.z(menuItem);
    }

    public void startActivityForResult(Intent intent, int i2) {
        h2(intent, i2, null);
    }

    public p61 t0() {
        u uVar = this.g0;
        if (uVar != null) {
            return uVar;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner for " + this + " when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    void t1(Bundle bundle) {
        this.H.T0();
        this.m = 1;
        this.S = false;
        this.f0.a(new g());
        O0(bundle);
        this.c0 = true;
        if (this.S) {
            this.f0.i(i.a.ON_CREATE);
            return;
        }
        throw new a0("Fragment " + this + " did not call through to super.onCreate()");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(ChatMessage.IS_IMAGE);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.r);
        if (this.J != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.J));
        }
        if (this.L != null) {
            sb.append(" tag=");
            sb.append(this.L);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // defpackage.u82
    public final p82 u() {
        return this.j0.b();
    }

    public androidx.lifecycle.q u0() {
        return this.h0;
    }

    boolean u1(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.M) {
            return false;
        }
        if (this.Q && this.R) {
            R0(menu, menuInflater);
            z = true;
        }
        return this.H.B(menu, menuInflater) | z;
    }

    void v1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.H.T0();
        this.D = true;
        this.g0 = new u(this, r(), new Runnable() { // from class: op0
            @Override // java.lang.Runnable
            public final void run() {
                Fragment.y(Fragment.this);
            }
        });
        View S0 = S0(layoutInflater, viewGroup, bundle);
        this.U = S0;
        if (S0 == null) {
            if (this.g0.d()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.g0 = null;
            return;
        }
        this.g0.c();
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.U + " for Fragment " + this);
        }
        ty2.b(this.U, this.g0);
        wy2.a(this.U, this.g0);
        vy2.a(this.U, this.g0);
        this.h0.q(this.g0);
    }

    void w0() {
        v0();
        this.d0 = this.r;
        this.r = UUID.randomUUID().toString();
        this.x = false;
        this.y = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.E = 0;
        this.F = null;
        this.H = new androidx.fragment.app.m();
        this.G = null;
        this.J = 0;
        this.K = 0;
        this.L = null;
        this.M = false;
        this.N = false;
    }

    void w1() {
        this.H.C();
        this.f0.i(i.a.ON_DESTROY);
        this.m = 0;
        this.S = false;
        this.c0 = false;
        T0();
        if (this.S) {
            return;
        }
        throw new a0("Fragment " + this + " did not call through to super.onDestroy()");
    }

    void x1() {
        this.H.D();
        if (this.U != null && this.g0.E().b().b(i.b.o)) {
            this.g0.a(i.a.ON_DESTROY);
        }
        this.m = 1;
        this.S = false;
        V0();
        if (this.S) {
            a81.b(this).d();
            this.D = false;
        } else {
            throw new a0("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    public final boolean y0() {
        return this.G != null && this.x;
    }

    void y1() {
        this.m = -1;
        this.S = false;
        W0();
        this.b0 = null;
        if (this.S) {
            if (this.H.I0()) {
                return;
            }
            this.H.C();
            this.H = new androidx.fragment.app.m();
            return;
        }
        throw new a0("Fragment " + this + " did not call through to super.onDetach()");
    }

    void z(boolean z) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        j jVar = this.X;
        if (jVar != null) {
            jVar.t = false;
        }
        if (this.U == null || (viewGroup = this.T) == null || (fragmentManager = this.F) == null) {
            return;
        }
        y r = y.r(viewGroup, fragmentManager);
        r.t();
        if (z) {
            this.G.i().post(new e(r));
        } else {
            r.k();
        }
        Handler handler = this.Y;
        if (handler != null) {
            handler.removeCallbacks(this.Z);
            this.Y = null;
        }
    }

    public final boolean z0() {
        return this.N;
    }

    LayoutInflater z1(Bundle bundle) {
        LayoutInflater X0 = X0(bundle);
        this.b0 = X0;
        return X0;
    }

    public void U0() {
    }

    public void M0(Fragment fragment) {
    }

    public void Y0(boolean z) {
    }

    public void b1(boolean z) {
    }

    public void d1(Menu menu) {
    }

    public void f1(boolean z) {
    }

    public void g1(Menu menu) {
    }

    public void h1(boolean z) {
    }

    public void k1(Bundle bundle) {
    }

    public void R0(Menu menu, MenuInflater menuInflater) {
    }

    public void n1(View view, Bundle bundle) {
    }

    public void i1(int i2, String[] strArr, int[] iArr) {
    }
}
