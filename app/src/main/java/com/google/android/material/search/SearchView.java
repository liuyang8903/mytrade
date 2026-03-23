package com.google.android.material.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import defpackage.a7;
import defpackage.aq1;
import defpackage.az2;
import defpackage.b22;
import defpackage.bg0;
import defpackage.c02;
import defpackage.ch0;
import defpackage.g03;
import defpackage.gb;
import defpackage.gd1;
import defpackage.ix2;
import defpackage.kd1;
import defpackage.kl0;
import defpackage.l70;
import defpackage.lf0;
import defpackage.mq2;
import defpackage.o02;
import defpackage.od1;
import defpackage.so2;
import defpackage.t02;
import defpackage.vc1;
import defpackage.wc1;
import defpackage.z03;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.b, vc1 {
    private static final int P = b22.w;
    private final i A;
    private final wc1 B;
    private final boolean C;
    private final ch0 D;
    private final Set E;
    private SearchBar F;
    private int G;
    private boolean H;
    private boolean I;
    private boolean J;
    private final int K;
    private boolean L;
    private boolean M;
    private b N;
    private Map O;
    final View m;
    final ClippableRoundedCornerLayout n;
    final View o;
    final View p;
    final FrameLayout q;
    final FrameLayout r;
    final MaterialToolbar s;
    final Toolbar t;
    final TextView u;
    final EditText v;
    final ImageButton w;
    final View x;
    final TouchObserverFrameLayout y;
    private final boolean z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class Behavior extends CoordinatorLayout.Behavior<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            if (searchView.x() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String o;
        int p;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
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

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.o);
            parcel.writeInt(this.p);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o = parcel.readString();
            this.p = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum b {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.S);
    }

    private void A(b bVar, boolean z) {
        if (this.N.equals(bVar)) {
            return;
        }
        if (z) {
            if (bVar == b.SHOWN) {
                setModalForAccessibility(true);
            } else if (bVar == b.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        this.N = bVar;
        Iterator it = new LinkedHashSet(this.E).iterator();
        if (it.hasNext()) {
            g03.a(it.next());
            throw null;
        }
        N(bVar);
    }

    private void B(boolean z, boolean z2) {
        if (z2) {
            this.s.setNavigationIcon((Drawable) null);
            return;
        }
        this.s.setNavigationOnClickListener(new View.OnClickListener() { // from class: qa2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.this.r();
            }
        });
        if (z) {
            bg0 bg0Var = new bg0(getContext());
            bg0Var.c(gd1.d(this, c02.s));
            this.s.setNavigationIcon(bg0Var);
        }
    }

    private void C() {
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    private void D() {
        this.w.setOnClickListener(new View.OnClickListener() { // from class: ga2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.j(SearchView.this, view);
            }
        });
        this.v.addTextChangedListener(new a());
    }

    private void E() {
        this.y.setOnTouchListener(new View.OnTouchListener() { // from class: pa2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.g(SearchView.this, view, motionEvent);
            }
        });
    }

    private void F() {
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.x.getLayoutParams();
        final int i = marginLayoutParams.leftMargin;
        final int i2 = marginLayoutParams.rightMargin;
        ix2.E0(this.x, new aq1() { // from class: ja2
            @Override // defpackage.aq1
            public final z03 a(View view, z03 z03Var) {
                return SearchView.f(marginLayoutParams, i, i2, view, z03Var);
            }
        });
    }

    private void G(int i, String str, String str2) {
        if (i != -1) {
            so2.r(this.v, i);
        }
        this.v.setText(str);
        this.v.setHint(str2);
    }

    private void H() {
        K();
        F();
        J();
    }

    private void I() {
        this.n.setOnTouchListener(new View.OnTouchListener() { // from class: oa2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.m(view, motionEvent);
            }
        });
    }

    private void J() {
        setUpStatusBarSpacer(getStatusBarHeight());
        ix2.E0(this.p, new aq1() { // from class: la2
            @Override // defpackage.aq1
            public final z03 a(View view, z03 z03Var) {
                return SearchView.l(SearchView.this, view, z03Var);
            }
        });
    }

    private void K() {
        az2.e(this.s, new az2.d() { // from class: ka2
            @Override // az2.d
            public final z03 a(View view, z03 z03Var, az2.e eVar) {
                return SearchView.k(SearchView.this, view, z03Var, eVar);
            }
        });
    }

    private void M(ViewGroup viewGroup, boolean z) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != this) {
                if (childAt.findViewById(this.n.getId()) != null) {
                    M((ViewGroup) childAt, z);
                } else if (z) {
                    this.O.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    ix2.A0(childAt, 4);
                } else {
                    Map map = this.O;
                    if (map != null && map.containsKey(childAt)) {
                        ix2.A0(childAt, ((Integer) this.O.get(childAt)).intValue());
                    }
                }
            }
        }
    }

    private void N(b bVar) {
        if (this.F == null || !this.C) {
            return;
        }
        if (bVar.equals(b.SHOWN)) {
            this.B.c();
        } else if (bVar.equals(b.HIDDEN)) {
            this.B.f();
        }
    }

    private void O() {
        MaterialToolbar materialToolbar = this.s;
        if (materialToolbar == null || w(materialToolbar)) {
            return;
        }
        int defaultNavigationIconResource = getDefaultNavigationIconResource();
        if (this.F == null) {
            this.s.setNavigationIcon(defaultNavigationIconResource);
            return;
        }
        Drawable r = lf0.r(a7.b(getContext(), defaultNavigationIconResource).mutate());
        if (this.s.getNavigationIconTint() != null) {
            lf0.n(r, this.s.getNavigationIconTint().intValue());
        }
        this.s.setNavigationIcon(new kl0(this.F.getNavigationIcon(), r));
        P();
    }

    private void P() {
        ImageButton d = mq2.d(this.s);
        if (d == null) {
            return;
        }
        int i = this.n.getVisibility() == 0 ? 1 : 0;
        Drawable q = lf0.q(d.getDrawable());
        if (q instanceof bg0) {
            ((bg0) q).setProgress(i);
        }
        if (q instanceof kl0) {
            ((kl0) q).a(i);
        }
    }

    public static /* synthetic */ z03 f(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, View view, z03 z03Var) {
        marginLayoutParams.leftMargin = i + z03Var.j();
        marginLayoutParams.rightMargin = i2 + z03Var.k();
        return z03Var;
    }

    public static /* synthetic */ boolean g(SearchView searchView, View view, MotionEvent motionEvent) {
        if (!searchView.s()) {
            return false;
        }
        searchView.p();
        return false;
    }

    private Window getActivityWindow() {
        Activity a2 = l70.a(getContext());
        if (a2 == null) {
            return null;
        }
        return a2.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.F;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(o02.O);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static /* synthetic */ void h(SearchView searchView) {
        searchView.v.clearFocus();
        SearchBar searchBar = searchView.F;
        if (searchBar != null) {
            searchBar.requestFocus();
        }
        az2.n(searchView.v, searchView.L);
    }

    public static /* synthetic */ void i(SearchView searchView) {
        if (searchView.v.requestFocus()) {
            searchView.v.sendAccessibilityEvent(8);
        }
        az2.s(searchView.v, searchView.L);
    }

    public static /* synthetic */ void j(SearchView searchView, View view) {
        searchView.q();
        searchView.z();
    }

    public static /* synthetic */ z03 k(SearchView searchView, View view, z03 z03Var, az2.e eVar) {
        boolean o = az2.o(searchView.s);
        searchView.s.setPadding((o ? eVar.c : eVar.a) + z03Var.j(), eVar.b, (o ? eVar.a : eVar.c) + z03Var.k(), eVar.d);
        return z03Var;
    }

    public static /* synthetic */ z03 l(SearchView searchView, View view, z03 z03Var) {
        searchView.getClass();
        int l = z03Var.l();
        searchView.setUpStatusBarSpacer(l);
        if (!searchView.M) {
            searchView.setStatusBarSpacerEnabledInternal(l > 0);
        }
        return z03Var;
    }

    public static /* synthetic */ boolean m(View view, MotionEvent motionEvent) {
        return true;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z) {
        this.p.setVisibility(z ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f) {
        ch0 ch0Var = this.D;
        if (ch0Var == null || this.o == null) {
            return;
        }
        this.o.setBackgroundColor(ch0Var.c(this.K, f));
    }

    private void setUpHeaderLayout(int i) {
        if (i != -1) {
            o(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this.q, false));
        }
    }

    private void setUpStatusBarSpacer(int i) {
        if (this.p.getLayoutParams().height != i) {
            this.p.getLayoutParams().height = i;
            this.p.requestLayout();
        }
    }

    private boolean u() {
        return this.N.equals(b.HIDDEN) || this.N.equals(b.HIDING);
    }

    private boolean w(Toolbar toolbar) {
        return lf0.q(toolbar.getNavigationIcon()) instanceof bg0;
    }

    public void L() {
        if (this.N.equals(b.SHOWN) || this.N.equals(b.SHOWING)) {
            return;
        }
        this.A.U();
    }

    public void Q() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.G = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // defpackage.vc1
    public void a() {
        if (u()) {
            return;
        }
        gb N = this.A.N();
        if (Build.VERSION.SDK_INT < 34 || this.F == null || N == null) {
            r();
        } else {
            this.A.p();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.z) {
            this.y.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    @Override // defpackage.vc1
    public void b(gb gbVar) {
        if (u() || this.F == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.A.a0(gbVar);
    }

    @Override // defpackage.vc1
    public void c(gb gbVar) {
        if (u() || this.F == null) {
            return;
        }
        this.A.V(gbVar);
    }

    @Override // defpackage.vc1
    public void d() {
        if (u() || this.F == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.A.o();
    }

    kd1 getBackHelper() {
        return this.A.r();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.Behavior<SearchView> getBehavior() {
        return new Behavior();
    }

    public b getCurrentTransitionState() {
        return this.N;
    }

    protected int getDefaultNavigationIconResource() {
        return t02.b;
    }

    public EditText getEditText() {
        return this.v;
    }

    public CharSequence getHint() {
        return this.v.getHint();
    }

    public TextView getSearchPrefix() {
        return this.u;
    }

    public CharSequence getSearchPrefixText() {
        return this.u.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.G;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.v.getText();
    }

    public Toolbar getToolbar() {
        return this.s;
    }

    public void o(View view) {
        this.q.addView(view);
        this.q.setVisibility(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        od1.e(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        Q();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setText(savedState.o);
        setVisible(savedState.p == 0);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.o = text == null ? null : text.toString();
        savedState.p = this.n.getVisibility();
        return savedState;
    }

    public void p() {
        this.v.post(new Runnable() { // from class: ia2
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.h(SearchView.this);
            }
        });
    }

    public void q() {
        this.v.setText("");
    }

    public void r() {
        if (this.N.equals(b.HIDDEN) || this.N.equals(b.HIDING)) {
            return;
        }
        this.A.M();
    }

    boolean s() {
        return this.G == 48;
    }

    public void setAnimatedNavigationIcon(boolean z) {
        this.H = z;
    }

    public void setAutoShowKeyboard(boolean z) {
        this.J = z;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        setUpBackgroundViewElevationOverlay(f);
    }

    public void setHint(CharSequence charSequence) {
        this.v.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z) {
        this.I = z;
    }

    public void setModalForAccessibility(boolean z) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z) {
            this.O = new HashMap(viewGroup.getChildCount());
        }
        M(viewGroup, z);
        if (z) {
            return;
        }
        this.O = null;
    }

    public void setOnMenuItemClickListener(Toolbar.g gVar) {
        this.s.setOnMenuItemClickListener(gVar);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.u.setText(charSequence);
        this.u.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z) {
        this.M = true;
        setStatusBarSpacerEnabledInternal(z);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.v.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z) {
        this.s.setTouchscreenBlocksFocus(z);
    }

    void setTransitionState(b bVar) {
        A(bVar, true);
    }

    public void setUseWindowInsetsController(boolean z) {
        this.L = z;
    }

    public void setVisible(boolean z) {
        boolean z2 = this.n.getVisibility() == 0;
        this.n.setVisibility(z ? 0 : 8);
        P();
        A(z ? b.SHOWN : b.HIDDEN, z2 != z);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.F = searchBar;
        this.A.S(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new View.OnClickListener() { // from class: ma2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchView.this.L();
                }
            });
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new Runnable() { // from class: na2
                        @Override // java.lang.Runnable
                        public final void run() {
                            SearchView.this.L();
                        }
                    });
                    this.v.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        O();
        C();
        N(getCurrentTransitionState());
    }

    public boolean t() {
        return this.H;
    }

    public boolean v() {
        return this.I;
    }

    public boolean x() {
        return this.F != null;
    }

    public void y() {
        this.v.postDelayed(new Runnable() { // from class: ha2
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.i(SearchView.this);
            }
        }, 100L);
    }

    void z() {
        if (this.J) {
            y();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SearchView(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.search.SearchView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setHint(int i) {
        this.v.setHint(i);
    }

    public void setText(int i) {
        this.v.setText(i);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SearchView.this.w.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
