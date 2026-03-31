package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import defpackage.c1;
import defpackage.e0;
import defpackage.ne3;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ab3 {
    private static WeakHashMap a = null;
    private static Field b = null;
    private static boolean c = false;
    private static final int[] d = {pa2.b, pa2.c, pa2.n, pa2.y, pa2.B, pa2.C, pa2.D, pa2.E, pa2.F, pa2.G, pa2.d, pa2.e, pa2.f, pa2.g, pa2.h, pa2.i, pa2.j, pa2.k, pa2.l, pa2.m, pa2.o, pa2.p, pa2.q, pa2.r, pa2.s, pa2.t, pa2.u, pa2.v, pa2.w, pa2.x, pa2.z, pa2.A};
    private static final wy1 e = new wy1() { // from class: za3
        @Override // defpackage.wy1
        public final v70 a(v70 v70Var) {
            return ab3.a(v70Var);
        }
    };
    private static final e f = new e();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends f {
        a(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends f {
        b(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return l.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            l.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends f {
        c(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return n.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            n.d(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends f {
        d(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // ab3.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static abstract class f {
        private final int a;
        private final Class b;
        private final int c;
        private final int d;

        f(int i, Class cls, int i2) {
            this(i, cls, 0, i2);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract Object c(View view);

        abstract void d(View view, Object obj);

        Object e(View view) {
            if (b()) {
                return c(view);
            }
            Object tag = view.getTag(this.a);
            if (this.b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        void f(View view, Object obj) {
            if (b()) {
                d(view, obj);
            } else if (g(e(view), obj)) {
                ab3.j(view);
                view.setTag(this.a, obj);
                ab3.S(view, this.d);
            }
        }

        abstract boolean g(Object obj, Object obj2);

        f(int i, Class cls, int i2, int i3) {
            this.a = i;
            this.b = cls;
            this.d = i2;
            this.c = i3;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return jb3.b ? jb3.b(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class h {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements View.OnApplyWindowInsetsListener {
            bf3 a = null;
            final /* synthetic */ View b;
            final /* synthetic */ by1 c;

            a(View view, by1 by1Var) {
                this.b = view;
                this.c = by1Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                bf3 A = bf3.A(windowInsets, view);
                int i = Build.VERSION.SDK_INT;
                if (i < 30) {
                    h.a(windowInsets, this.b);
                    if (A.equals(this.a)) {
                        return this.c.a(view, A).y();
                    }
                }
                this.a = A;
                bf3 a = this.c.a(view, A);
                if (i >= 30) {
                    return a.y();
                }
                ab3.g0(view);
                return a.y();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(pa2.U);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static bf3 b(View view, bf3 bf3Var, Rect rect) {
            WindowInsets y = bf3Var.y();
            if (y != null) {
                return bf3.A(view.computeSystemWindowInsets(y, rect), view);
            }
            rect.setEmpty();
            return bf3Var;
        }

        static ColorStateList c(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode d(View view) {
            return view.getBackgroundTintMode();
        }

        static float e(View view) {
            return view.getElevation();
        }

        static String f(View view) {
            return view.getTransitionName();
        }

        static float g(View view) {
            return view.getTranslationZ();
        }

        static float h(View view) {
            return view.getZ();
        }

        static boolean i(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void j(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void k(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void l(View view, float f) {
            view.setElevation(f);
        }

        static void m(View view, by1 by1Var) {
            a aVar = by1Var != null ? new a(view, by1Var) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(pa2.M, aVar);
            }
            if (view.getTag(pa2.L) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(pa2.U));
            }
        }

        static void n(View view, String str) {
            view.setTransitionName(str);
        }

        static void o(View view, float f) {
            view.setTranslationZ(f);
        }

        static void p(View view, float f) {
            view.setZ(f);
        }

        static void q(View view) {
            view.stopNestedScroll();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class i {
        public static bf3 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            bf3 z = bf3.z(rootWindowInsets);
            z.v(z);
            z.d(view.getRootView());
            return z;
        }

        static void b(View view, int i, int i2) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class j {
        static void a(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class k {
        static int a(View view) {
            return view.getImportantForAutofill();
        }

        static void b(View view, int i) {
            view.setImportantForAutofill(i);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class l {
        static CharSequence a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean b(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean c(View view) {
            return view.isScreenReaderFocusable();
        }

        static void d(View view, boolean z) {
            view.setAccessibilityHeading(z);
        }

        static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(View view, boolean z) {
            view.setScreenReaderFocusable(z);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class m {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class n {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static CharSequence b(View view) {
            return view.getStateDescription();
        }

        public static dg3 c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return dg3.f(windowInsetsController);
            }
            return null;
        }

        static void d(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class o {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static v70 b(View view, v70 v70Var) {
            ContentInfo f = v70Var.f();
            ContentInfo performReceiveContent = view.performReceiveContent(f);
            if (performReceiveContent == null) {
                return null;
            }
            return performReceiveContent == f ? v70Var : v70.g(performReceiveContent);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class p {
        private static final ArrayList d = new ArrayList();
        private WeakHashMap a = null;
        private SparseArray b = null;
        private WeakReference c = null;

        p() {
        }

        static p a(View view) {
            int i = pa2.S;
            p pVar = (p) view.getTag(i);
            if (pVar != null) {
                return pVar;
            }
            p pVar2 = new p();
            view.setTag(i, pVar2);
            return pVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View c = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (c != null) {
                            return c;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray d() {
            if (this.b == null) {
                this.b = new SparseArray();
            }
            return this.b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            int size;
            ArrayList arrayList = (ArrayList) view.getTag(pa2.T);
            if (arrayList == null || arrayList.size() - 1 < 0) {
                return false;
            }
            he3.a(arrayList.get(size));
            throw null;
        }

        private void g() {
            WeakHashMap weakHashMap = this.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.a == null) {
                        this.a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = d;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View c = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (c != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference(c));
                }
            }
            return c != null;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int indexOfKey;
            WeakReference weakReference2 = this.c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.c = new WeakReference(keyEvent);
            SparseArray d2 = d();
            if (keyEvent.getAction() != 1 || (indexOfKey = d2.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) d2.valueAt(indexOfKey);
                d2.removeAt(indexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) d2.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && view.isAttachedToWindow()) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    public static int A(View view) {
        return view.getMinimumHeight();
    }

    public static void A0(View view, ne3.b bVar) {
        ne3.e(view, bVar);
    }

    public static int B(View view) {
        return view.getMinimumWidth();
    }

    public static void B0(View view, float f2) {
        h.p(view, f2);
    }

    public static String[] C(View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.a(view) : (String[]) view.getTag(pa2.O);
    }

    private static f C0() {
        return new c(pa2.Q, CharSequence.class, 64, 30);
    }

    public static ViewParent D(View view) {
        return view.getParentForAccessibility();
    }

    public static void D0(View view) {
        h.q(view);
    }

    public static bf3 E(View view) {
        return i.a(view);
    }

    public static CharSequence F(View view) {
        return (CharSequence) C0().e(view);
    }

    public static String G(View view) {
        return h.f(view);
    }

    public static float H(View view) {
        return h.g(view);
    }

    public static dg3 I(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return ge3.b(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static int J(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float K(View view) {
        return h.h(view);
    }

    public static boolean L(View view) {
        return m(view) != null;
    }

    public static boolean M(View view) {
        return view.hasTransientState();
    }

    public static boolean N(View view) {
        Boolean bool = (Boolean) b().e(view);
        return bool != null && bool.booleanValue();
    }

    public static boolean O(View view) {
        return view.isAttachedToWindow();
    }

    public static boolean P(View view) {
        return view.isLaidOut();
    }

    public static boolean Q(View view) {
        return h.i(view);
    }

    public static boolean R(View view) {
        Boolean bool = (Boolean) i0().e(view);
        return bool != null && bool.booleanValue();
    }

    static void S(View view, int i2) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = o(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z ? 32 : 2048);
                obtain.setContentChangeTypes(i2);
                if (z) {
                    obtain.getText().add(o(view));
                    r0(view);
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i2 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i2);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(o(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i2);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e2);
                }
            }
        }
    }

    public static void T(View view, int i2) {
        view.offsetLeftAndRight(i2);
    }

    public static void U(View view, int i2) {
        view.offsetTopAndBottom(i2);
    }

    public static bf3 V(View view, bf3 bf3Var) {
        WindowInsets y = bf3Var.y();
        if (y != null) {
            WindowInsets b2 = g.b(view, y);
            if (!b2.equals(y)) {
                return bf3.A(b2, view);
            }
        }
        return bf3Var;
    }

    public static void W(View view, c1 c1Var) {
        view.onInitializeAccessibilityNodeInfo(c1Var.a1());
    }

    private static f X() {
        return new b(pa2.K, CharSequence.class, 8, 28);
    }

    public static boolean Y(View view, int i2, Bundle bundle) {
        return view.performAccessibilityAction(i2, bundle);
    }

    public static v70 Z(View view, v70 v70Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + v70Var + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.b(view, v70Var);
        }
        vy1 vy1Var = (vy1) view.getTag(pa2.N);
        if (vy1Var == null) {
            return v(view).a(v70Var);
        }
        v70 a2 = vy1Var.a(view, v70Var);
        if (a2 == null) {
            return null;
        }
        return v(view).a(a2);
    }

    public static void a0(View view) {
        view.postInvalidateOnAnimation();
    }

    private static f b() {
        return new d(pa2.J, Boolean.class, 28);
    }

    public static void b0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static int c(View view, CharSequence charSequence, f1 f1Var) {
        int q = q(view, charSequence);
        if (q != -1) {
            d(view, new c1.a(q, charSequence, f1Var));
        }
        return q;
    }

    public static void c0(View view, Runnable runnable, long j2) {
        view.postOnAnimationDelayed(runnable, j2);
    }

    private static void d(View view, c1.a aVar) {
        j(view);
        e0(aVar.b(), view);
        p(view).add(aVar);
        S(view, 0);
    }

    public static void d0(View view, int i2) {
        e0(i2, view);
        S(view, 0);
    }

    public static dc3 e(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        dc3 dc3Var = (dc3) a.get(view);
        if (dc3Var != null) {
            return dc3Var;
        }
        dc3 dc3Var2 = new dc3(view);
        a.put(view, dc3Var2);
        return dc3Var2;
    }

    private static void e0(int i2, View view) {
        List p2 = p(view);
        for (int i3 = 0; i3 < p2.size(); i3++) {
            if (((c1.a) p2.get(i3)).b() == i2) {
                p2.remove(i3);
                return;
            }
        }
    }

    public static bf3 f(View view, bf3 bf3Var, Rect rect) {
        return h.b(view, bf3Var, rect);
    }

    public static void f0(View view, c1.a aVar, CharSequence charSequence, f1 f1Var) {
        if (f1Var == null && charSequence == null) {
            d0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, f1Var));
        }
    }

    public static bf3 g(View view, bf3 bf3Var) {
        int i2 = Build.VERSION.SDK_INT;
        WindowInsets y = bf3Var.y();
        if (y != null) {
            WindowInsets a2 = i2 >= 30 ? n.a(view, y) : g.a(view, y);
            if (!a2.equals(y)) {
                return bf3.A(a2, view);
            }
        }
        return bf3Var;
    }

    public static void g0(View view) {
        g.c(view);
    }

    static boolean h(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return p.a(view).b(view, keyEvent);
    }

    public static void h0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.b(view, context, iArr, attributeSet, typedArray, i2, i3);
        }
    }

    static boolean i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return p.a(view).f(keyEvent);
    }

    private static f i0() {
        return new a(pa2.P, Boolean.class, 28);
    }

    static void j(View view) {
        e0 l2 = l(view);
        if (l2 == null) {
            l2 = new e0();
        }
        j0(view, l2);
    }

    public static void j0(View view, e0 e0Var) {
        if (e0Var == null && (m(view) instanceof e0.a)) {
            e0Var = new e0();
        }
        r0(view);
        view.setAccessibilityDelegate(e0Var == null ? null : e0Var.d());
    }

    public static int k() {
        return View.generateViewId();
    }

    public static void k0(View view, boolean z) {
        b().f(view, Boolean.valueOf(z));
    }

    public static e0 l(View view) {
        View.AccessibilityDelegate m2 = m(view);
        if (m2 == null) {
            return null;
        }
        return m2 instanceof e0.a ? ((e0.a) m2).a : new e0(m2);
    }

    public static void l0(View view, CharSequence charSequence) {
        X().f(view, charSequence);
        if (charSequence != null) {
            f.a(view);
        } else {
            f.d(view);
        }
    }

    private static View.AccessibilityDelegate m(View view) {
        return Build.VERSION.SDK_INT >= 29 ? m.a(view) : n(view);
    }

    public static void m0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    private static View.AccessibilityDelegate n(View view) {
        if (c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static void n0(View view, ColorStateList colorStateList) {
        h.j(view, colorStateList);
    }

    public static CharSequence o(View view) {
        return (CharSequence) X().e(view);
    }

    public static void o0(View view, PorterDuff.Mode mode) {
        h.k(view, mode);
    }

    private static List p(View view) {
        int i2 = pa2.H;
        ArrayList arrayList = (ArrayList) view.getTag(i2);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i2, arrayList2);
        return arrayList2;
    }

    public static void p0(View view, float f2) {
        h.l(view, f2);
    }

    private static int q(View view, CharSequence charSequence) {
        List p2 = p(view);
        for (int i2 = 0; i2 < p2.size(); i2++) {
            if (TextUtils.equals(charSequence, ((c1.a) p2.get(i2)).c())) {
                return ((c1.a) p2.get(i2)).b();
            }
        }
        int i3 = -1;
        int i4 = 0;
        while (true) {
            int[] iArr = d;
            if (i4 >= iArr.length || i3 != -1) {
                break;
            }
            int i5 = iArr[i4];
            boolean z = true;
            for (int i6 = 0; i6 < p2.size(); i6++) {
                z &= ((c1.a) p2.get(i6)).b() != i5;
            }
            if (z) {
                i3 = i5;
            }
            i4++;
        }
        return i3;
    }

    public static void q0(View view, int i2) {
        view.setImportantForAccessibility(i2);
    }

    public static ColorStateList r(View view) {
        return h.c(view);
    }

    private static void r0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static PorterDuff.Mode s(View view) {
        return h.d(view);
    }

    public static void s0(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            k.b(view, i2);
        }
    }

    public static Display t(View view) {
        return view.getDisplay();
    }

    public static void t0(View view, by1 by1Var) {
        h.m(view, by1Var);
    }

    public static float u(View view) {
        return h.e(view);
    }

    public static void u0(View view, c32 c32Var) {
        if (Build.VERSION.SDK_INT >= 24) {
            j.a(view, ya3.a(c32Var != null ? c32Var.a() : null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static wy1 v(View view) {
        return view instanceof wy1 ? (wy1) view : e;
    }

    public static void v0(View view, boolean z) {
        i0().f(view, Boolean.valueOf(z));
    }

    public static boolean w(View view) {
        return view.getFitsSystemWindows();
    }

    public static void w0(View view, int i2, int i3) {
        i.b(view, i2, i3);
    }

    public static int x(View view) {
        return view.getImportantForAccessibility();
    }

    public static void x0(View view, CharSequence charSequence) {
        C0().f(view, charSequence);
    }

    public static int y(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return k.a(view);
        }
        return 0;
    }

    public static void y0(View view, String str) {
        h.n(view, str);
    }

    public static int z(View view) {
        return view.getLayoutDirection();
    }

    public static void z0(View view, float f2) {
        h.o(view, f2);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
        private final WeakHashMap m = new WeakHashMap();

        e() {
        }

        private void b(Map.Entry entry) {
            View view = (View) entry.getKey();
            boolean booleanValue = ((Boolean) entry.getValue()).booleanValue();
            boolean z = view.isShown() && view.getWindowVisibility() == 0;
            if (booleanValue != z) {
                ab3.S(view, z ? 16 : 32);
                entry.setValue(Boolean.valueOf(z));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.m.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                c(view);
            }
        }

        void d(View view) {
            this.m.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator it = this.m.entrySet().iterator();
                while (it.hasNext()) {
                    b((Map.Entry) it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public static /* synthetic */ v70 a(v70 v70Var) {
        return v70Var;
    }
}
