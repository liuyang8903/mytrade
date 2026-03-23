package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.h0;
import androidx.lifecycle.i;
import defpackage.a7;
import defpackage.ak2;
import defpackage.aq1;
import defpackage.c70;
import defpackage.d02;
import defpackage.d12;
import defpackage.d22;
import defpackage.d81;
import defpackage.e03;
import defpackage.g7;
import defpackage.i6;
import defpackage.ix2;
import defpackage.k02;
import defpackage.k70;
import defpackage.m2;
import defpackage.my2;
import defpackage.o22;
import defpackage.p41;
import defpackage.p61;
import defpackage.pa0;
import defpackage.py2;
import defpackage.q12;
import defpackage.q51;
import defpackage.ql1;
import defpackage.s6;
import defpackage.t6;
import defpackage.tp1;
import defpackage.u42;
import defpackage.uf2;
import defpackage.v22;
import defpackage.xj2;
import defpackage.y6;
import defpackage.z03;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.metaquotes.channels.ChatMessage;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class AppCompatDelegateImpl extends androidx.appcompat.app.b implements e.a, LayoutInflater.Factory2 {
    private static final uf2 v0 = new uf2();
    private static final boolean w0 = false;
    private static final int[] x0 = {R.attr.windowBackground};
    private static final boolean y0 = !"robolectric".equals(Build.FINGERPRINT);
    ActionBar A;
    MenuInflater B;
    private CharSequence C;
    private pa0 D;
    private f E;
    private q F;
    m2 G;
    ActionBarContextView H;
    PopupWindow I;
    Runnable J;
    my2 K;
    private boolean L;
    private boolean M;
    ViewGroup N;
    private TextView O;
    private View P;
    private boolean Q;
    private boolean R;
    boolean S;
    boolean T;
    boolean U;
    boolean V;
    boolean W;
    private boolean X;
    private PanelFeatureState[] Y;
    private PanelFeatureState Z;
    private boolean a0;
    private boolean b0;
    private boolean c0;
    boolean d0;
    private Configuration e0;
    private int f0;
    private int g0;
    private int h0;
    private boolean i0;
    private n j0;
    private n k0;
    boolean l0;
    int m0;
    private final Runnable n0;
    private boolean o0;
    private Rect p0;
    private Rect q0;
    private g7 r0;
    private androidx.appcompat.app.e s0;
    private OnBackInvokedDispatcher t0;
    private OnBackInvokedCallback u0;
    final Object v;
    final Context w;
    Window x;
    private l y;
    final i6 z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    protected static final class PanelFeatureState {
        int a;
        int b;
        int c;
        int d;
        int e;
        int f;
        ViewGroup g;
        View h;
        View i;
        androidx.appcompat.view.menu.e j;
        androidx.appcompat.view.menu.c k;
        Context l;
        boolean m;
        boolean n;
        boolean o;
        public boolean p;
        boolean q = false;
        boolean r;
        Bundle s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        @SuppressLint({"BanParcelableUsage"})
        private static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();
            int m;
            boolean n;
            Bundle o;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            class a implements Parcelable.ClassLoaderCreator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.a(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }
            }

            SavedState() {
            }

            static SavedState a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.m = parcel.readInt();
                boolean z = parcel.readInt() == 1;
                savedState.n = z;
                if (z) {
                    savedState.o = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.m);
                parcel.writeInt(this.n ? 1 : 0);
                if (this.n) {
                    parcel.writeBundle(this.o);
                }
            }
        }

        PanelFeatureState(int i) {
            this.a = i;
        }

        androidx.appcompat.view.menu.k a(j.a aVar) {
            if (this.j == null) {
                return null;
            }
            if (this.k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.l, q12.l);
                this.k = cVar;
                cVar.g(aVar);
                this.j.b(this.k);
            }
            return this.k.h(this.g);
        }

        public boolean b() {
            if (this.h == null) {
                return false;
            }
            return this.i != null || this.k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.R(this.k);
            }
            this.j = eVar;
            if (eVar == null || (cVar = this.k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(d02.a, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                newTheme.applyStyle(i, true);
            }
            newTheme.resolveAttribute(d02.E, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                newTheme.applyStyle(i2, true);
            } else {
                newTheme.applyStyle(d22.d, true);
            }
            k70 k70Var = new k70(context, 0);
            k70Var.getTheme().setTo(newTheme);
            this.l = k70Var;
            TypedArray obtainStyledAttributes = k70Var.obtainStyledAttributes(v22.A0);
            this.b = obtainStyledAttributes.getResourceId(v22.D0, 0);
            this.f = obtainStyledAttributes.getResourceId(v22.C0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.m0 & 1) != 0) {
                appCompatDelegateImpl.h0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.m0 & 4096) != 0) {
                appCompatDelegateImpl2.h0(o22.Z0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.l0 = false;
            appCompatDelegateImpl3.m0 = 0;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements aq1 {
        b() {
        }

        @Override // defpackage.aq1
        public z03 a(View view, z03 z03Var) {
            int l = z03Var.l();
            int e1 = AppCompatDelegateImpl.this.e1(z03Var, null);
            if (l != e1) {
                z03Var = z03Var.r(z03Var.j(), e1, z03Var.k(), z03Var.i());
            }
            return ix2.c0(view, z03Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements Runnable {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a extends py2 {
            a() {
            }

            @Override // defpackage.oy2
            public void b(View view) {
                AppCompatDelegateImpl.this.H.setAlpha(1.0f);
                AppCompatDelegateImpl.this.K.g(null);
                AppCompatDelegateImpl.this.K = null;
            }

            @Override // defpackage.py2, defpackage.oy2
            public void c(View view) {
                AppCompatDelegateImpl.this.H.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.I.showAtLocation(appCompatDelegateImpl.H, 55, 0, 0);
            AppCompatDelegateImpl.this.i0();
            if (!AppCompatDelegateImpl.this.T0()) {
                AppCompatDelegateImpl.this.H.setAlpha(1.0f);
                AppCompatDelegateImpl.this.H.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.H.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.K = ix2.e(appCompatDelegateImpl2.H).b(1.0f);
                AppCompatDelegateImpl.this.K.g(new a());
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e extends py2 {
        e() {
        }

        @Override // defpackage.oy2
        public void b(View view) {
            AppCompatDelegateImpl.this.H.setAlpha(1.0f);
            AppCompatDelegateImpl.this.K.g(null);
            AppCompatDelegateImpl.this.K = null;
        }

        @Override // defpackage.py2, defpackage.oy2
        public void c(View view) {
            AppCompatDelegateImpl.this.H.setVisibility(0);
            if (AppCompatDelegateImpl.this.H.getParent() instanceof View) {
                ix2.n0((View) AppCompatDelegateImpl.this.H.getParent());
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z) {
            AppCompatDelegateImpl.this.Y(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback u0 = AppCompatDelegateImpl.this.u0();
            if (u0 == null) {
                return true;
            }
            u0.onMenuOpened(o22.Z0, eVar);
            return true;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class g implements m2.a {
        private m2.a a;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a extends py2 {
            a() {
            }

            @Override // defpackage.oy2
            public void b(View view) {
                AppCompatDelegateImpl.this.H.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.H.getParent() instanceof View) {
                    ix2.n0((View) AppCompatDelegateImpl.this.H.getParent());
                }
                AppCompatDelegateImpl.this.H.k();
                AppCompatDelegateImpl.this.K.g(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.K = null;
                ix2.n0(appCompatDelegateImpl2.N);
            }
        }

        public g(m2.a aVar) {
            this.a = aVar;
        }

        @Override // m2.a
        public boolean a(m2 m2Var, MenuItem menuItem) {
            return this.a.a(m2Var, menuItem);
        }

        @Override // m2.a
        public void b(m2 m2Var) {
            this.a.b(m2Var);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.I != null) {
                appCompatDelegateImpl.x.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.J);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.H != null) {
                appCompatDelegateImpl2.i0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.K = ix2.e(appCompatDelegateImpl3.H).b(0.0f);
                AppCompatDelegateImpl.this.K.g(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            i6 i6Var = appCompatDelegateImpl4.z;
            if (i6Var != null) {
                i6Var.g(appCompatDelegateImpl4.G);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.G = null;
            ix2.n0(appCompatDelegateImpl5.N);
            AppCompatDelegateImpl.this.c1();
        }

        @Override // m2.a
        public boolean c(m2 m2Var, Menu menu) {
            return this.a.c(m2Var, menu);
        }

        @Override // m2.a
        public boolean d(m2 m2Var, Menu menu) {
            ix2.n0(AppCompatDelegateImpl.this.N);
            return this.a.d(m2Var, menu);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class h {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class i {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales;
            LocaleList locales2;
            boolean equals;
            locales = configuration.getLocales();
            locales2 = configuration2.getLocales();
            equals = locales.equals(locales2);
            if (equals) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static d81 b(Configuration configuration) {
            LocaleList locales;
            String languageTags;
            locales = configuration.getLocales();
            languageTags = locales.toLanguageTags();
            return d81.c(languageTags);
        }

        public static void c(d81 d81Var) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(d81Var.h());
            LocaleList.setDefault(forLanguageTags);
        }

        static void d(Configuration configuration, d81 d81Var) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(d81Var.h());
            configuration.setLocales(forLanguageTags);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class j {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            i = configuration.colorMode;
            int i9 = i & 3;
            i2 = configuration2.colorMode;
            if (i9 != (i2 & 3)) {
                i7 = configuration3.colorMode;
                i8 = configuration2.colorMode;
                configuration3.colorMode = i7 | (i8 & 3);
            }
            i3 = configuration.colorMode;
            int i10 = i3 & 12;
            i4 = configuration2.colorMode;
            if (i10 != (i4 & 12)) {
                i5 = configuration3.colorMode;
                i6 = configuration2.colorMode;
                configuration3.colorMode = i5 | (i6 & 12);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class k {
        static OnBackInvokedDispatcher a(Activity activity) {
            OnBackInvokedDispatcher onBackInvokedDispatcher;
            onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            return onBackInvokedDispatcher;
        }

        static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.d
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    AppCompatDelegateImpl.this.C0();
                }
            };
            t6.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            t6.a(obj).unregisterOnBackInvokedCallback(s6.a(obj2));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class m extends n {
        private final PowerManager c;

        m(Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public int c() {
            return h.a(this.c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public void d() {
            AppCompatDelegateImpl.this.f();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    abstract class n {
        private BroadcastReceiver a;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                n.this.d();
            }
        }

        n() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.w.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter b = b();
            if (b == null || b.countActions() == 0) {
                return;
            }
            if (this.a == null) {
                this.a = new a();
            }
            AppCompatDelegateImpl.this.w.registerReceiver(this.a, b);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class o extends n {
        private final androidx.appcompat.app.i c;

        o(androidx.appcompat.app.i iVar) {
            super();
            this.c = iVar;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public int c() {
            return this.c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public void d() {
            AppCompatDelegateImpl.this.f();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class p extends ContentFrameLayout {
        public p(Context context) {
            super(context);
        }

        private boolean b(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.g0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.a0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(a7.b(getContext(), i));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class q implements j.a {
        q() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z) {
            androidx.appcompat.view.menu.e F = eVar.F();
            boolean z2 = F != eVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                eVar = F;
            }
            PanelFeatureState l0 = appCompatDelegateImpl.l0(eVar);
            if (l0 != null) {
                if (!z2) {
                    AppCompatDelegateImpl.this.b0(l0, z);
                } else {
                    AppCompatDelegateImpl.this.X(l0.a, l0, F);
                    AppCompatDelegateImpl.this.b0(l0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback u0;
            if (eVar != eVar.F()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.S || (u0 = appCompatDelegateImpl.u0()) == null || AppCompatDelegateImpl.this.d0) {
                return true;
            }
            u0.onMenuOpened(o22.Z0, eVar);
            return true;
        }
    }

    AppCompatDelegateImpl(Activity activity, i6 i6Var) {
        this(activity, null, i6Var, activity);
    }

    private boolean E0(int i2, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState s0 = s0(i2, true);
        if (s0.o) {
            return false;
        }
        return O0(s0, keyEvent);
    }

    private boolean H0(int i2, KeyEvent keyEvent) {
        boolean z;
        pa0 pa0Var;
        if (this.G != null) {
            return false;
        }
        boolean z2 = true;
        PanelFeatureState s0 = s0(i2, true);
        if (i2 != 0 || (pa0Var = this.D) == null || !pa0Var.d() || ViewConfiguration.get(this.w).hasPermanentMenuKey()) {
            boolean z3 = s0.o;
            if (z3 || s0.n) {
                b0(s0, true);
                z2 = z3;
            } else {
                if (s0.m) {
                    if (s0.r) {
                        s0.m = false;
                        z = O0(s0, keyEvent);
                    } else {
                        z = true;
                    }
                    if (z) {
                        L0(s0, keyEvent);
                    }
                }
                z2 = false;
            }
        } else if (this.D.b()) {
            z2 = this.D.g();
        } else {
            if (!this.d0 && O0(s0, keyEvent)) {
                z2 = this.D.h();
            }
            z2 = false;
        }
        if (z2) {
            AudioManager audioManager = (AudioManager) this.w.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return z2;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void L0(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.L0(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):void");
    }

    private boolean N0(PanelFeatureState panelFeatureState, int i2, KeyEvent keyEvent, int i3) {
        androidx.appcompat.view.menu.e eVar;
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.m || O0(panelFeatureState, keyEvent)) && (eVar = panelFeatureState.j) != null) {
            z = eVar.performShortcut(i2, keyEvent, i3);
        }
        if (z && (i3 & 1) == 0 && this.D == null) {
            b0(panelFeatureState, true);
        }
        return z;
    }

    private boolean O0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        pa0 pa0Var;
        pa0 pa0Var2;
        pa0 pa0Var3;
        if (this.d0) {
            return false;
        }
        if (panelFeatureState.m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.Z;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            b0(panelFeatureState2, false);
        }
        Window.Callback u0 = u0();
        if (u0 != null) {
            panelFeatureState.i = u0.onCreatePanelView(panelFeatureState.a);
        }
        int i2 = panelFeatureState.a;
        boolean z = i2 == 0 || i2 == 108;
        if (z && (pa0Var3 = this.D) != null) {
            pa0Var3.c();
        }
        if (panelFeatureState.i == null) {
            if (z) {
                M0();
            }
            androidx.appcompat.view.menu.e eVar = panelFeatureState.j;
            if (eVar == null || panelFeatureState.r) {
                if (eVar == null && (!y0(panelFeatureState) || panelFeatureState.j == null)) {
                    return false;
                }
                if (z && this.D != null) {
                    if (this.E == null) {
                        this.E = new f();
                    }
                    this.D.a(panelFeatureState.j, this.E);
                }
                panelFeatureState.j.i0();
                if (!u0.onCreatePanelMenu(panelFeatureState.a, panelFeatureState.j)) {
                    panelFeatureState.c(null);
                    if (z && (pa0Var = this.D) != null) {
                        pa0Var.a(null, this.E);
                    }
                    return false;
                }
                panelFeatureState.r = false;
            }
            panelFeatureState.j.i0();
            Bundle bundle = panelFeatureState.s;
            if (bundle != null) {
                panelFeatureState.j.S(bundle);
                panelFeatureState.s = null;
            }
            if (!u0.onPreparePanel(0, panelFeatureState.i, panelFeatureState.j)) {
                if (z && (pa0Var2 = this.D) != null) {
                    pa0Var2.a(null, this.E);
                }
                panelFeatureState.j.h0();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.p = z2;
            panelFeatureState.j.setQwertyMode(z2);
            panelFeatureState.j.h0();
        }
        panelFeatureState.m = true;
        panelFeatureState.n = false;
        this.Z = panelFeatureState;
        return true;
    }

    private void P0(boolean z) {
        pa0 pa0Var = this.D;
        if (pa0Var == null || !pa0Var.d() || (ViewConfiguration.get(this.w).hasPermanentMenuKey() && !this.D.f())) {
            PanelFeatureState s0 = s0(0, true);
            s0.q = true;
            b0(s0, false);
            L0(s0, null);
            return;
        }
        Window.Callback u0 = u0();
        if (this.D.b() && z) {
            this.D.g();
            if (this.d0) {
                return;
            }
            u0.onPanelClosed(o22.Z0, s0(0, true).j);
            return;
        }
        if (u0 == null || this.d0) {
            return;
        }
        if (this.l0 && (this.m0 & 1) != 0) {
            this.x.getDecorView().removeCallbacks(this.n0);
            this.n0.run();
        }
        PanelFeatureState s02 = s0(0, true);
        androidx.appcompat.view.menu.e eVar = s02.j;
        if (eVar == null || s02.r || !u0.onPreparePanel(0, s02.i, eVar)) {
            return;
        }
        u0.onMenuOpened(o22.Z0, s02.j);
        this.D.h();
    }

    private int Q0(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return o22.Z0;
        }
        if (i2 != 9) {
            return i2;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean R(boolean z) {
        return S(z, true);
    }

    private boolean S(boolean z, boolean z2) {
        if (this.d0) {
            return false;
        }
        int W = W();
        int B0 = B0(this.w, W);
        d81 V = Build.VERSION.SDK_INT < 33 ? V(this.w) : null;
        if (!z2 && V != null) {
            V = r0(this.w.getResources().getConfiguration());
        }
        boolean b1 = b1(B0, V, z);
        if (W == 0) {
            q0(this.w).e();
        } else {
            n nVar = this.j0;
            if (nVar != null) {
                nVar.a();
            }
        }
        if (W == 3) {
            p0(this.w).e();
            return b1;
        }
        n nVar2 = this.k0;
        if (nVar2 != null) {
            nVar2.a();
        }
        return b1;
    }

    private void T() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.N.findViewById(R.id.content);
        View decorView = this.x.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.w.obtainStyledAttributes(v22.A0);
        obtainStyledAttributes.getValue(v22.M0, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(v22.N0, contentFrameLayout.getMinWidthMinor());
        int i2 = v22.K0;
        if (obtainStyledAttributes.hasValue(i2)) {
            obtainStyledAttributes.getValue(i2, contentFrameLayout.getFixedWidthMajor());
        }
        int i3 = v22.L0;
        if (obtainStyledAttributes.hasValue(i3)) {
            obtainStyledAttributes.getValue(i3, contentFrameLayout.getFixedWidthMinor());
        }
        int i4 = v22.I0;
        if (obtainStyledAttributes.hasValue(i4)) {
            obtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedHeightMajor());
        }
        int i5 = v22.J0;
        if (obtainStyledAttributes.hasValue(i5)) {
            obtainStyledAttributes.getValue(i5, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void U(Window window) {
        if (this.x != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof l) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        l lVar = new l(callback);
        this.y = lVar;
        window.setCallback(lVar);
        e0 u = e0.u(this.w, null, x0);
        Drawable h2 = u.h(0);
        if (h2 != null) {
            window.setBackgroundDrawable(h2);
        }
        u.x();
        this.x = window;
        if (Build.VERSION.SDK_INT < 33 || this.t0 != null) {
            return;
        }
        M(null);
    }

    private boolean U0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.x.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int W() {
        int i2 = this.f0;
        return i2 != -100 ? i2 : androidx.appcompat.app.b.o();
    }

    private void Y0() {
        if (this.M) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void Z() {
        n nVar = this.j0;
        if (nVar != null) {
            nVar.a();
        }
        n nVar2 = this.k0;
        if (nVar2 != null) {
            nVar2.a();
        }
    }

    private AppCompatActivity Z0() {
        for (Context context = this.w; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a1(Configuration configuration) {
        Activity activity = (Activity) this.v;
        if (activity instanceof p61) {
            if (((p61) activity).E().b().b(i.b.o)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.c0 || this.d0) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean b1(int r11, defpackage.d81 r12, boolean r13) {
        /*
            r10 = this;
            android.content.Context r1 = r10.w
            r4 = 0
            r5 = 0
            r0 = r10
            r2 = r11
            r3 = r12
            android.content.res.Configuration r11 = r0.c0(r1, r2, r3, r4, r5)
            android.content.Context r12 = r0.w
            int r12 = r10.o0(r12)
            android.content.res.Configuration r1 = r0.e0
            if (r1 != 0) goto L1f
            android.content.Context r1 = r0.w
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
        L1f:
            int r4 = r1.uiMode
            r4 = r4 & 48
            int r5 = r11.uiMode
            r5 = r5 & 48
            d81 r1 = r10.r0(r1)
            r6 = 0
            if (r3 != 0) goto L30
            r7 = r6
            goto L34
        L30:
            d81 r7 = r10.r0(r11)
        L34:
            r8 = 0
            if (r4 == r5) goto L3a
            r4 = 512(0x200, float:7.17E-43)
            goto L3b
        L3a:
            r4 = 0
        L3b:
            if (r7 == 0) goto L45
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L45
            r4 = r4 | 8196(0x2004, float:1.1485E-41)
        L45:
            int r1 = ~r12
            r1 = r1 & r4
            r9 = 1
            if (r1 == 0) goto L8c
            if (r13 == 0) goto L8c
            boolean r13 = r0.b0
            if (r13 == 0) goto L8c
            boolean r13 = androidx.appcompat.app.AppCompatDelegateImpl.y0
            if (r13 != 0) goto L58
            boolean r13 = r0.c0
            if (r13 == 0) goto L8c
        L58:
            java.lang.Object r13 = r0.v
            boolean r1 = r13 instanceof android.app.Activity
            if (r1 == 0) goto L8c
            android.app.Activity r13 = (android.app.Activity) r13
            boolean r13 = r13.isChild()
            if (r13 != 0) goto L8c
            int r13 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r13 < r1) goto L83
            r13 = r4 & 8192(0x2000, float:1.148E-41)
            if (r13 == 0) goto L83
            java.lang.Object r13 = r0.v
            android.app.Activity r13 = (android.app.Activity) r13
            android.view.Window r13 = r13.getWindow()
            android.view.View r13 = r13.getDecorView()
            int r11 = r11.getLayoutDirection()
            r13.setLayoutDirection(r11)
        L83:
            java.lang.Object r11 = r0.v
            android.app.Activity r11 = (android.app.Activity) r11
            defpackage.s2.r(r11)
            r11 = 1
            goto L8d
        L8c:
            r11 = 0
        L8d:
            if (r11 != 0) goto L9a
            if (r4 == 0) goto L9a
            r11 = r4 & r12
            if (r11 != r4) goto L96
            r8 = 1
        L96:
            r10.d1(r5, r7, r8, r6)
            goto L9b
        L9a:
            r9 = r11
        L9b:
            if (r9 == 0) goto Lb7
            java.lang.Object r11 = r0.v
            boolean r12 = r11 instanceof androidx.appcompat.app.AppCompatActivity
            if (r12 == 0) goto Lb7
            r12 = r4 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto Lac
            androidx.appcompat.app.AppCompatActivity r11 = (androidx.appcompat.app.AppCompatActivity) r11
            r11.l0(r2)
        Lac:
            r11 = r4 & 4
            if (r11 == 0) goto Lb7
            java.lang.Object r11 = r0.v
            androidx.appcompat.app.AppCompatActivity r11 = (androidx.appcompat.app.AppCompatActivity) r11
            r11.k0(r3)
        Lb7:
            if (r7 == 0) goto Lca
            android.content.Context r11 = r0.w
            android.content.res.Resources r11 = r11.getResources()
            android.content.res.Configuration r11 = r11.getConfiguration()
            d81 r11 = r10.r0(r11)
            r10.S0(r11)
        Lca:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.b1(int, d81, boolean):boolean");
    }

    private Configuration c0(Context context, int i2, d81 d81Var, Configuration configuration, boolean z) {
        int i3 = i2 != 1 ? i2 != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (d81Var != null) {
            R0(configuration2, d81Var);
        }
        return configuration2;
    }

    private ViewGroup d0() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.w.obtainStyledAttributes(v22.A0);
        int i2 = v22.F0;
        if (!obtainStyledAttributes.hasValue(i2)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(v22.O0, false)) {
            H(1);
        } else if (obtainStyledAttributes.getBoolean(i2, false)) {
            H(o22.Z0);
        }
        if (obtainStyledAttributes.getBoolean(v22.G0, false)) {
            H(109);
        }
        if (obtainStyledAttributes.getBoolean(v22.H0, false)) {
            H(10);
        }
        this.V = obtainStyledAttributes.getBoolean(v22.B0, false);
        obtainStyledAttributes.recycle();
        k0();
        this.x.getDecorView();
        LayoutInflater from = LayoutInflater.from(this.w);
        if (this.W) {
            viewGroup = this.U ? (ViewGroup) from.inflate(q12.q, (ViewGroup) null) : (ViewGroup) from.inflate(q12.p, (ViewGroup) null);
        } else if (this.V) {
            viewGroup = (ViewGroup) from.inflate(q12.h, (ViewGroup) null);
            this.T = false;
            this.S = false;
        } else if (this.S) {
            TypedValue typedValue = new TypedValue();
            this.w.getTheme().resolveAttribute(d02.d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new k70(this.w, typedValue.resourceId) : this.w).inflate(q12.r, (ViewGroup) null);
            pa0 pa0Var = (pa0) viewGroup.findViewById(d12.q);
            this.D = pa0Var;
            pa0Var.setWindowCallback(u0());
            if (this.T) {
                this.D.i(109);
            }
            if (this.Q) {
                this.D.i(2);
            }
            if (this.R) {
                this.D.i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.S + ", windowActionBarOverlay: " + this.T + ", android:windowIsFloating: " + this.V + ", windowActionModeOverlay: " + this.U + ", windowNoTitle: " + this.W + " }");
        }
        ix2.E0(viewGroup, new b());
        if (this.D == null) {
            this.O = (TextView) viewGroup.findViewById(d12.S);
        }
        h0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(d12.b);
        ViewGroup viewGroup2 = (ViewGroup) this.x.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.x.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void d1(int i2, d81 d81Var, boolean z, Configuration configuration) {
        Resources resources = this.w.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i2 | (resources.getConfiguration().uiMode & (-49));
        if (d81Var != null) {
            R0(configuration2, d81Var);
        }
        resources.updateConfiguration(configuration2, null);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            androidx.appcompat.app.g.a(resources);
        }
        int i4 = this.g0;
        if (i4 != 0) {
            this.w.setTheme(i4);
            if (i3 >= 23) {
                this.w.getTheme().applyStyle(this.g0, true);
            }
        }
        if (z && (this.v instanceof Activity)) {
            a1(configuration2);
        }
    }

    private void f1(View view) {
        view.setBackgroundColor((ix2.O(view) & 8192) != 0 ? c70.c(this.w, k02.b) : c70.c(this.w, k02.a));
    }

    private void j0() {
        if (this.M) {
            return;
        }
        this.N = d0();
        CharSequence t0 = t0();
        if (!TextUtils.isEmpty(t0)) {
            pa0 pa0Var = this.D;
            if (pa0Var != null) {
                pa0Var.setWindowTitle(t0);
            } else if (M0() != null) {
                M0().s(t0);
            } else {
                TextView textView = this.O;
                if (textView != null) {
                    textView.setText(t0);
                }
            }
        }
        T();
        K0(this.N);
        this.M = true;
        PanelFeatureState s0 = s0(0, false);
        if (this.d0) {
            return;
        }
        if (s0 == null || s0.j == null) {
            z0(o22.Z0);
        }
    }

    private void k0() {
        if (this.x == null) {
            Object obj = this.v;
            if (obj instanceof Activity) {
                U(((Activity) obj).getWindow());
            }
        }
        if (this.x == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration m0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f2 = configuration.fontScale;
            float f3 = configuration2.fontScale;
            if (f2 != f3) {
                configuration3.fontScale = f3;
            }
            int i2 = configuration.mcc;
            int i3 = configuration2.mcc;
            if (i2 != i3) {
                configuration3.mcc = i3;
            }
            int i4 = configuration.mnc;
            int i5 = configuration2.mnc;
            if (i4 != i5) {
                configuration3.mnc = i5;
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 24) {
                i.a(configuration, configuration2, configuration3);
            } else if (!tp1.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i7 = configuration.touchscreen;
            int i8 = configuration2.touchscreen;
            if (i7 != i8) {
                configuration3.touchscreen = i8;
            }
            int i9 = configuration.keyboard;
            int i10 = configuration2.keyboard;
            if (i9 != i10) {
                configuration3.keyboard = i10;
            }
            int i11 = configuration.keyboardHidden;
            int i12 = configuration2.keyboardHidden;
            if (i11 != i12) {
                configuration3.keyboardHidden = i12;
            }
            int i13 = configuration.navigation;
            int i14 = configuration2.navigation;
            if (i13 != i14) {
                configuration3.navigation = i14;
            }
            int i15 = configuration.navigationHidden;
            int i16 = configuration2.navigationHidden;
            if (i15 != i16) {
                configuration3.navigationHidden = i16;
            }
            int i17 = configuration.orientation;
            int i18 = configuration2.orientation;
            if (i17 != i18) {
                configuration3.orientation = i18;
            }
            int i19 = configuration.screenLayout & 15;
            int i20 = configuration2.screenLayout;
            if (i19 != (i20 & 15)) {
                configuration3.screenLayout |= i20 & 15;
            }
            int i21 = configuration.screenLayout & 192;
            int i22 = configuration2.screenLayout;
            if (i21 != (i22 & 192)) {
                configuration3.screenLayout |= i22 & 192;
            }
            int i23 = configuration.screenLayout & 48;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 48)) {
                configuration3.screenLayout |= i24 & 48;
            }
            int i25 = configuration.screenLayout & 768;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & 768)) {
                configuration3.screenLayout |= i26 & 768;
            }
            if (i6 >= 26) {
                j.a(configuration, configuration2, configuration3);
            }
            int i27 = configuration.uiMode & 15;
            int i28 = configuration2.uiMode;
            if (i27 != (i28 & 15)) {
                configuration3.uiMode |= i28 & 15;
            }
            int i29 = configuration.uiMode & 48;
            int i30 = configuration2.uiMode;
            if (i29 != (i30 & 48)) {
                configuration3.uiMode |= i30 & 48;
            }
            int i31 = configuration.screenWidthDp;
            int i32 = configuration2.screenWidthDp;
            if (i31 != i32) {
                configuration3.screenWidthDp = i32;
            }
            int i33 = configuration.screenHeightDp;
            int i34 = configuration2.screenHeightDp;
            if (i33 != i34) {
                configuration3.screenHeightDp = i34;
            }
            int i35 = configuration.smallestScreenWidthDp;
            int i36 = configuration2.smallestScreenWidthDp;
            if (i35 != i36) {
                configuration3.smallestScreenWidthDp = i36;
            }
            int i37 = configuration.densityDpi;
            int i38 = configuration2.densityDpi;
            if (i37 != i38) {
                configuration3.densityDpi = i38;
            }
        }
        return configuration3;
    }

    private int o0(Context context) {
        if (!this.i0 && (this.v instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i2 = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.v.getClass()), i2 >= 29 ? 269221888 : i2 >= 24 ? 786432 : 0);
                if (activityInfo != null) {
                    this.h0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                this.h0 = 0;
            }
        }
        this.i0 = true;
        return this.h0;
    }

    private n p0(Context context) {
        if (this.k0 == null) {
            this.k0 = new m(context);
        }
        return this.k0;
    }

    private n q0(Context context) {
        if (this.j0 == null) {
            this.j0 = new o(androidx.appcompat.app.i.a(context));
        }
        return this.j0;
    }

    private void v0() {
        j0();
        if (this.S && this.A == null) {
            Object obj = this.v;
            if (obj instanceof Activity) {
                this.A = new androidx.appcompat.app.j((Activity) this.v, this.T);
            } else if (obj instanceof Dialog) {
                this.A = new androidx.appcompat.app.j((Dialog) this.v);
            }
            ActionBar actionBar = this.A;
            if (actionBar != null) {
                actionBar.q(this.o0);
            }
        }
    }

    private boolean w0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.i;
        if (view != null) {
            panelFeatureState.h = view;
            return true;
        }
        if (panelFeatureState.j == null) {
            return false;
        }
        if (this.F == null) {
            this.F = new q();
        }
        View view2 = (View) panelFeatureState.a(this.F);
        panelFeatureState.h = view2;
        return view2 != null;
    }

    private boolean x0(PanelFeatureState panelFeatureState) {
        panelFeatureState.d(n0());
        panelFeatureState.g = new p(panelFeatureState.l);
        panelFeatureState.c = 81;
        return true;
    }

    private boolean y0(PanelFeatureState panelFeatureState) {
        Resources.Theme theme;
        Context context = this.w;
        int i2 = panelFeatureState.a;
        if ((i2 == 0 || i2 == 108) && this.D != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme2 = context.getTheme();
            theme2.resolveAttribute(d02.d, typedValue, true);
            if (typedValue.resourceId != 0) {
                theme = context.getResources().newTheme();
                theme.setTo(theme2);
                theme.applyStyle(typedValue.resourceId, true);
                theme.resolveAttribute(d02.e, typedValue, true);
            } else {
                theme2.resolveAttribute(d02.e, typedValue, true);
                theme = null;
            }
            if (typedValue.resourceId != 0) {
                if (theme == null) {
                    theme = context.getResources().newTheme();
                    theme.setTo(theme2);
                }
                theme.applyStyle(typedValue.resourceId, true);
            }
            if (theme != null) {
                k70 k70Var = new k70(context, 0);
                k70Var.getTheme().setTo(theme);
                context = k70Var;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.W(this);
        panelFeatureState.c(eVar);
        return true;
    }

    private void z0(int i2) {
        this.m0 = (1 << i2) | this.m0;
        if (this.l0) {
            return;
        }
        ix2.i0(this.x.getDecorView(), this.n0);
        this.l0 = true;
    }

    @Override // androidx.appcompat.app.b
    public void A(Bundle bundle) {
        j0();
    }

    public boolean A0() {
        return this.L;
    }

    @Override // androidx.appcompat.app.b
    public void B() {
        ActionBar t = t();
        if (t != null) {
            t.r(true);
        }
    }

    int B0(Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return q0(context).c();
                }
                return -1;
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    return p0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i2;
    }

    boolean C0() {
        boolean z = this.a0;
        this.a0 = false;
        PanelFeatureState s0 = s0(0, false);
        if (s0 != null && s0.o) {
            if (!z) {
                b0(s0, true);
            }
            return true;
        }
        m2 m2Var = this.G;
        if (m2Var != null) {
            m2Var.c();
            return true;
        }
        ActionBar t = t();
        return t != null && t.g();
    }

    @Override // androidx.appcompat.app.b
    public void D() {
        S(true, false);
    }

    boolean D0(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            this.a0 = (keyEvent.getFlags() & ChatMessage.IS_IMAGE) != 0;
        } else if (i2 == 82) {
            E0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.b
    public void E() {
        ActionBar t = t();
        if (t != null) {
            t.r(false);
        }
    }

    boolean F0(int i2, KeyEvent keyEvent) {
        ActionBar t = t();
        if (t != null && t.n(i2, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.Z;
        if (panelFeatureState != null && N0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.Z;
            if (panelFeatureState2 != null) {
                panelFeatureState2.n = true;
            }
            return true;
        }
        if (this.Z == null) {
            PanelFeatureState s0 = s0(0, true);
            O0(s0, keyEvent);
            boolean N0 = N0(s0, keyEvent.getKeyCode(), keyEvent, 1);
            s0.m = false;
            if (N0) {
                return true;
            }
        }
        return false;
    }

    boolean G0(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            if (i2 == 82) {
                H0(0, keyEvent);
                return true;
            }
        } else if (C0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.b
    public boolean H(int i2) {
        int Q0 = Q0(i2);
        if (this.W && Q0 == 108) {
            return false;
        }
        if (this.S && Q0 == 1) {
            this.S = false;
        }
        if (Q0 == 1) {
            Y0();
            this.W = true;
            return true;
        }
        if (Q0 == 2) {
            Y0();
            this.Q = true;
            return true;
        }
        if (Q0 == 5) {
            Y0();
            this.R = true;
            return true;
        }
        if (Q0 == 10) {
            Y0();
            this.U = true;
            return true;
        }
        if (Q0 == 108) {
            Y0();
            this.S = true;
            return true;
        }
        if (Q0 != 109) {
            return this.x.requestFeature(Q0);
        }
        Y0();
        this.T = true;
        return true;
    }

    @Override // androidx.appcompat.app.b
    public void I(int i2) {
        j0();
        ViewGroup viewGroup = (ViewGroup) this.N.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.w).inflate(i2, viewGroup);
        this.y.c(this.x.getCallback());
    }

    void I0(int i2) {
        ActionBar t;
        if (i2 != 108 || (t = t()) == null) {
            return;
        }
        t.h(true);
    }

    @Override // androidx.appcompat.app.b
    public void J(View view) {
        j0();
        ViewGroup viewGroup = (ViewGroup) this.N.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.y.c(this.x.getCallback());
    }

    void J0(int i2) {
        if (i2 == 108) {
            ActionBar t = t();
            if (t != null) {
                t.h(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            PanelFeatureState s0 = s0(i2, true);
            if (s0.o) {
                b0(s0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.b
    public void K(View view, ViewGroup.LayoutParams layoutParams) {
        j0();
        ViewGroup viewGroup = (ViewGroup) this.N.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.y.c(this.x.getCallback());
    }

    @Override // androidx.appcompat.app.b
    public void M(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.M(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.t0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.u0) != null) {
            k.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.u0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.v;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                this.t0 = k.a((Activity) this.v);
                c1();
            }
        }
        this.t0 = onBackInvokedDispatcher;
        c1();
    }

    final ActionBar M0() {
        return this.A;
    }

    @Override // androidx.appcompat.app.b
    public void N(int i2) {
        this.g0 = i2;
    }

    @Override // androidx.appcompat.app.b
    public final void O(CharSequence charSequence) {
        this.C = charSequence;
        pa0 pa0Var = this.D;
        if (pa0Var != null) {
            pa0Var.setWindowTitle(charSequence);
            return;
        }
        if (M0() != null) {
            M0().s(charSequence);
            return;
        }
        TextView textView = this.O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    void R0(Configuration configuration, d81 d81Var) {
        if (Build.VERSION.SDK_INT >= 24) {
            i.d(configuration, d81Var);
        } else {
            configuration.setLocale(d81Var.d(0));
            configuration.setLayoutDirection(d81Var.d(0));
        }
    }

    void S0(d81 d81Var) {
        if (Build.VERSION.SDK_INT >= 24) {
            i.c(d81Var);
        } else {
            Locale.setDefault(d81Var.d(0));
        }
    }

    final boolean T0() {
        ViewGroup viewGroup;
        return this.M && (viewGroup = this.N) != null && viewGroup.isLaidOut();
    }

    d81 V(Context context) {
        d81 s;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 || (s = androidx.appcompat.app.b.s()) == null) {
            return null;
        }
        d81 r0 = r0(context.getApplicationContext().getResources().getConfiguration());
        d81 b2 = i2 >= 24 ? androidx.appcompat.app.f.b(s, r0) : s.f() ? d81.e() : d81.c(h.b(s.d(0)));
        return b2.f() ? r0 : b2;
    }

    boolean V0() {
        if (this.t0 == null) {
            return false;
        }
        PanelFeatureState s0 = s0(0, false);
        return (s0 != null && s0.o) || this.G != null;
    }

    public m2 W0(m2.a aVar) {
        i6 i6Var;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        m2 m2Var = this.G;
        if (m2Var != null) {
            m2Var.c();
        }
        g gVar = new g(aVar);
        ActionBar t = t();
        if (t != null) {
            m2 t2 = t.t(gVar);
            this.G = t2;
            if (t2 != null && (i6Var = this.z) != null) {
                i6Var.h(t2);
            }
        }
        if (this.G == null) {
            this.G = X0(gVar);
        }
        c1();
        return this.G;
    }

    void X(int i2, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i2 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.Y;
                if (i2 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i2];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.o) && !this.d0) {
            this.y.d(this.x.getCallback(), i2, menu);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    defpackage.m2 X0(m2.a r8) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.X0(m2$a):m2");
    }

    void Y(androidx.appcompat.view.menu.e eVar) {
        if (this.X) {
            return;
        }
        this.X = true;
        this.D.j();
        Window.Callback u0 = u0();
        if (u0 != null && !this.d0) {
            u0.onPanelClosed(o22.Z0, eVar);
        }
        this.X = false;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        PanelFeatureState l0;
        Window.Callback u0 = u0();
        if (u0 == null || this.d0 || (l0 = l0(eVar.F())) == null) {
            return false;
        }
        return u0.onMenuItemSelected(l0.a, menuItem);
    }

    void a0(int i2) {
        b0(s0(i2, true), true);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        P0(true);
    }

    void b0(PanelFeatureState panelFeatureState, boolean z) {
        ViewGroup viewGroup;
        pa0 pa0Var;
        if (z && panelFeatureState.a == 0 && (pa0Var = this.D) != null && pa0Var.b()) {
            Y(panelFeatureState.j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.w.getSystemService("window");
        if (windowManager != null && panelFeatureState.o && (viewGroup = panelFeatureState.g) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                X(panelFeatureState.a, panelFeatureState, null);
            }
        }
        panelFeatureState.m = false;
        panelFeatureState.n = false;
        panelFeatureState.o = false;
        panelFeatureState.h = null;
        panelFeatureState.q = true;
        if (this.Z == panelFeatureState) {
            this.Z = null;
        }
        if (panelFeatureState.a == 0) {
            c1();
        }
    }

    void c1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean V0 = V0();
            if (V0 && this.u0 == null) {
                this.u0 = k.b(this.t0, this);
            } else {
                if (V0 || (onBackInvokedCallback = this.u0) == null) {
                    return;
                }
                k.c(this.t0, onBackInvokedCallback);
                this.u0 = null;
            }
        }
    }

    @Override // androidx.appcompat.app.b
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        j0();
        ((ViewGroup) this.N.findViewById(R.id.content)).addView(view, layoutParams);
        this.y.c(this.x.getCallback());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View e0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        if (this.r0 == null) {
            TypedArray obtainStyledAttributes = this.w.obtainStyledAttributes(v22.A0);
            String string = obtainStyledAttributes.getString(v22.E0);
            obtainStyledAttributes.recycle();
            if (string == null) {
                this.r0 = new g7();
            } else {
                try {
                    this.r0 = (g7) this.w.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.r0 = new g7();
                }
            }
        }
        boolean z2 = w0;
        boolean z3 = false;
        if (z2) {
            if (this.s0 == null) {
                this.s0 = new androidx.appcompat.app.e();
            }
            if (this.s0.a(attributeSet)) {
                z = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    z3 = U0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    z3 = true;
                }
                z = z3;
            }
        } else {
            z = false;
        }
        return this.r0.r(view, str, context, attributeSet, z, z2, true, g0.c());
    }

    final int e1(z03 z03Var, Rect rect) {
        boolean z;
        boolean z2;
        int l2 = z03Var != null ? z03Var.l() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.H;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.H.getLayoutParams();
            if (this.H.isShown()) {
                if (this.p0 == null) {
                    this.p0 = new Rect();
                    this.q0 = new Rect();
                }
                Rect rect2 = this.p0;
                Rect rect3 = this.q0;
                if (z03Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(z03Var.j(), z03Var.l(), z03Var.k(), z03Var.i());
                }
                h0.a(this.N, rect2, rect3);
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                z03 J = ix2.J(this.N);
                int j2 = J == null ? 0 : J.j();
                int k2 = J == null ? 0 : J.k();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 <= 0 || this.P != null) {
                    View view = this.P;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != j2 || marginLayoutParams2.rightMargin != k2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = j2;
                            marginLayoutParams2.rightMargin = k2;
                            this.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.w);
                    this.P = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = j2;
                    layoutParams.rightMargin = k2;
                    this.N.addView(this.P, -1, layoutParams);
                }
                View view3 = this.P;
                r5 = view3 != null;
                if (r5 && view3.getVisibility() != 0) {
                    f1(this.P);
                }
                if (!this.U && r5) {
                    l2 = 0;
                }
                z = r5;
                r5 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                r5 = false;
            }
            if (r5) {
                this.H.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.P;
        if (view4 != null) {
            view4.setVisibility(z ? 0 : 8);
        }
        return l2;
    }

    @Override // androidx.appcompat.app.b
    public boolean f() {
        return R(true);
    }

    void f0() {
        androidx.appcompat.view.menu.e eVar;
        pa0 pa0Var = this.D;
        if (pa0Var != null) {
            pa0Var.j();
        }
        if (this.I != null) {
            this.x.getDecorView().removeCallbacks(this.J);
            if (this.I.isShowing()) {
                try {
                    this.I.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.I = null;
        }
        i0();
        PanelFeatureState s0 = s0(0, false);
        if (s0 == null || (eVar = s0.j) == null) {
            return;
        }
        eVar.close();
    }

    boolean g0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.v;
        if (((obj instanceof p41.a) || (obj instanceof y6)) && (decorView = this.x.getDecorView()) != null && p41.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.y.b(this.x.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? D0(keyCode, keyEvent) : G0(keyCode, keyEvent);
    }

    void h0(int i2) {
        PanelFeatureState s0;
        PanelFeatureState s02 = s0(i2, true);
        if (s02.j != null) {
            Bundle bundle = new Bundle();
            s02.j.U(bundle);
            if (bundle.size() > 0) {
                s02.s = bundle;
            }
            s02.j.i0();
            s02.j.clear();
        }
        s02.r = true;
        s02.q = true;
        if ((i2 != 108 && i2 != 0) || this.D == null || (s0 = s0(0, false)) == null) {
            return;
        }
        s0.m = false;
        O0(s0, null);
    }

    @Override // androidx.appcompat.app.b
    public Context i(Context context) {
        Context context2;
        this.b0 = true;
        int B0 = B0(context, W());
        if (androidx.appcompat.app.b.w(context)) {
            androidx.appcompat.app.b.Q(context);
        }
        d81 V = V(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(c0(context2, B0, V, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof k70) {
            try {
                ((k70) context2).a(c0(context2, B0, V, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!y0) {
            return super.i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration c0 = c0(context2, B0, V, !configuration2.equals(configuration3) ? m0(configuration2, configuration3) : null, true);
        k70 k70Var = new k70(context2, d22.e);
        k70Var.a(c0);
        try {
            if (context2.getTheme() != null) {
                u42.f.a(k70Var.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.i(k70Var);
    }

    void i0() {
        my2 my2Var = this.K;
        if (my2Var != null) {
            my2Var.c();
        }
    }

    @Override // androidx.appcompat.app.b
    public View l(int i2) {
        j0();
        return this.x.findViewById(i2);
    }

    PanelFeatureState l0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.Y;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i2];
            if (panelFeatureState != null && panelFeatureState.j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.b
    public Context n() {
        return this.w;
    }

    final Context n0() {
        ActionBar t = t();
        Context j2 = t != null ? t.j() : null;
        return j2 == null ? this.w : j2;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return e0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.b
    public int p() {
        return this.f0;
    }

    @Override // androidx.appcompat.app.b
    public MenuInflater r() {
        if (this.B == null) {
            v0();
            ActionBar actionBar = this.A;
            this.B = new ak2(actionBar != null ? actionBar.j() : this.w);
        }
        return this.B;
    }

    d81 r0(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? i.b(configuration) : d81.c(h.b(configuration.locale));
    }

    protected PanelFeatureState s0(int i2, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.Y;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i2) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i2 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.Y = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i2];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i2);
        panelFeatureStateArr[i2] = panelFeatureState2;
        return panelFeatureState2;
    }

    @Override // androidx.appcompat.app.b
    public ActionBar t() {
        v0();
        return this.A;
    }

    final CharSequence t0() {
        Object obj = this.v;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.C;
    }

    @Override // androidx.appcompat.app.b
    public void u() {
        LayoutInflater from = LayoutInflater.from(this.w);
        if (from.getFactory() == null) {
            q51.a(from, this);
        } else {
            if (from.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    final Window.Callback u0() {
        return this.x.getCallback();
    }

    @Override // androidx.appcompat.app.b
    public void v() {
        if (M0() == null || t().k()) {
            return;
        }
        z0(0);
    }

    @Override // androidx.appcompat.app.b
    public void x(Configuration configuration) {
        ActionBar t;
        if (this.S && this.M && (t = t()) != null) {
            t.l(configuration);
        }
        androidx.appcompat.widget.g.b().g(this.w);
        this.e0 = new Configuration(this.w.getResources().getConfiguration());
        S(false, false);
    }

    @Override // androidx.appcompat.app.b
    public void y(Bundle bundle) {
        String str;
        this.b0 = true;
        R(false);
        k0();
        Object obj = this.v;
        if (obj instanceof Activity) {
            try {
                str = ql1.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                ActionBar M0 = M0();
                if (M0 == null) {
                    this.o0 = true;
                } else {
                    M0.q(true);
                }
            }
            androidx.appcompat.app.b.d(this);
        }
        this.e0 = new Configuration(this.w.getResources().getConfiguration());
        this.c0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    @Override // androidx.appcompat.app.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.v
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.b.F(r3)
        L9:
            boolean r0 = r3.l0
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.x
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.n0
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.d0 = r0
            int r0 = r3.f0
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.v
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            uf2 r0 = androidx.appcompat.app.AppCompatDelegateImpl.v0
            java.lang.Object r1 = r3.v
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            uf2 r0 = androidx.appcompat.app.AppCompatDelegateImpl.v0
            java.lang.Object r1 = r3.v
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.ActionBar r0 = r3.A
            if (r0 == 0) goto L5b
            r0.m()
        L5b:
            r3.Z()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.z():void");
    }

    AppCompatDelegateImpl(Dialog dialog, i6 i6Var) {
        this(dialog.getContext(), dialog.getWindow(), i6Var, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private AppCompatDelegateImpl(Context context, Window window, i6 i6Var, Object obj) {
        AppCompatActivity Z0;
        this.K = null;
        this.L = true;
        this.f0 = -100;
        this.n0 = new a();
        this.w = context;
        this.z = i6Var;
        this.v = obj;
        if (this.f0 == -100 && (obj instanceof Dialog) && (Z0 = Z0()) != null) {
            this.f0 = Z0.g0().p();
        }
        if (this.f0 == -100) {
            uf2 uf2Var = v0;
            Integer num = (Integer) uf2Var.get(obj.getClass().getName());
            if (num != null) {
                this.f0 = num.intValue();
                uf2Var.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            U(window);
        }
        androidx.appcompat.widget.g.h();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class l extends e03 {
        private boolean n;
        private boolean o;
        private boolean p;

        l(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.o = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.o = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.n = true;
                callback.onContentChanged();
            } finally {
                this.n = false;
            }
        }

        public void d(Window.Callback callback, int i, Menu menu) {
            try {
                this.p = true;
                callback.onPanelClosed(i, menu);
            } finally {
                this.p = false;
            }
        }

        @Override // defpackage.e03, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.o ? a().dispatchKeyEvent(keyEvent) : AppCompatDelegateImpl.this.g0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // defpackage.e03, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.F0(keyEvent.getKeyCode(), keyEvent);
        }

        final ActionMode e(ActionMode.Callback callback) {
            xj2.a aVar = new xj2.a(AppCompatDelegateImpl.this.w, callback);
            m2 W0 = AppCompatDelegateImpl.this.W0(aVar);
            if (W0 != null) {
                return aVar.e(W0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.n) {
                a().onContentChanged();
            }
        }

        @Override // defpackage.e03, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // defpackage.e03, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return super.onCreatePanelView(i);
        }

        @Override // defpackage.e03, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.I0(i);
            return true;
        }

        @Override // defpackage.e03, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            if (this.p) {
                a().onPanelClosed(i, menu);
            } else {
                super.onPanelClosed(i, menu);
                AppCompatDelegateImpl.this.J0(i);
            }
        }

        @Override // defpackage.e03, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.f0(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (eVar != null) {
                eVar.f0(false);
            }
            return onPreparePanel;
        }

        @Override // defpackage.e03, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
            androidx.appcompat.view.menu.e eVar;
            PanelFeatureState s0 = AppCompatDelegateImpl.this.s0(0, true);
            if (s0 == null || (eVar = s0.j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i);
            }
        }

        @Override // defpackage.e03, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return AppCompatDelegateImpl.this.A0() ? e(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // defpackage.e03, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (AppCompatDelegateImpl.this.A0() && i == 0) {
                return e(callback);
            }
            return super.onWindowStartingActionMode(callback, i);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.f0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }
    }

    @Override // androidx.appcompat.app.b
    public void C(Bundle bundle) {
    }

    void K0(ViewGroup viewGroup) {
    }
}
