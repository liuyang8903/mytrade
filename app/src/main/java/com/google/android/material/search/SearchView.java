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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import defpackage.a7;
import defpackage.ab3;
import defpackage.bf3;
import defpackage.by1;
import defpackage.ci1;
import defpackage.da2;
import defpackage.di1;
import defpackage.eo0;
import defpackage.fi0;
import defpackage.he3;
import defpackage.kb;
import defpackage.lb2;
import defpackage.m92;
import defpackage.n51;
import defpackage.pi1;
import defpackage.pj0;
import defpackage.q80;
import defpackage.rh0;
import defpackage.v03;
import defpackage.vc3;
import defpackage.wi1;
import defpackage.y23;
import defpackage.y92;
import defpackage.zi1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.b, ci1 {
    private static final int Q = lb2.z;
    private final boolean A;
    private final l B;
    private final di1 C;
    private final boolean D;
    private final pj0 E;
    private final Set F;
    private SearchBar G;
    private int H;
    private boolean I;
    private boolean J;
    private boolean K;
    private final int L;
    private boolean M;
    private boolean N;
    private b O;
    private Map P;
    final View m;
    final ClippableRoundedCornerLayout n;
    final View o;
    final View p;
    final FrameLayout q;
    final FrameLayout r;
    final MaterialToolbar s;
    final Toolbar t;
    final TextView u;
    final LinearLayout v;
    final EditText w;
    final ImageButton x;
    final View y;
    final TouchObserverFrameLayout z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String o;
        int p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum b {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.P);
    }

    private void A(b bVar, boolean z) {
        if (this.O.equals(bVar)) {
            return;
        }
        if (z) {
            O(bVar);
        }
        this.O = bVar;
        Iterator it = new LinkedHashSet(this.F).iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
        N(bVar);
        SearchBar searchBar = this.G;
        if (searchBar == null || bVar != b.HIDDEN) {
            return;
        }
        searchBar.sendAccessibilityEvent(8);
    }

    private void B(boolean z, boolean z2) {
        if (z2) {
            this.s.setNavigationIcon((Drawable) null);
            return;
        }
        this.s.setNavigationOnClickListener(new View.OnClickListener() { // from class: ml2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.this.r();
            }
        });
        if (z) {
            fi0 fi0Var = new fi0(getContext());
            fi0Var.c(pi1.d(this, m92.m));
            this.s.setNavigationIcon(fi0Var);
        }
    }

    private void C() {
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    private void D() {
        this.x.setOnClickListener(new View.OnClickListener() { // from class: cl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.j(SearchView.this, view);
            }
        });
        this.w.addTextChangedListener(new a());
    }

    private void E() {
        this.z.setOnTouchListener(new View.OnTouchListener() { // from class: ll2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.g(SearchView.this, view, motionEvent);
            }
        });
    }

    private void F() {
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.y.getLayoutParams();
        final int i = marginLayoutParams.leftMargin;
        final int i2 = marginLayoutParams.rightMargin;
        ab3.t0(this.y, new by1() { // from class: fl2
            @Override // defpackage.by1
            public final bf3 a(View view, bf3 bf3Var) {
                return SearchView.f(marginLayoutParams, i, i2, view, bf3Var);
            }
        });
    }

    private void G(int i, String str, String str2) {
        if (i != -1) {
            v03.o(this.w, i);
        }
        this.w.setText(str);
        this.w.setHint(str2);
    }

    private void H() {
        K();
        F();
        J();
    }

    private void I() {
        this.n.setOnTouchListener(new View.OnTouchListener() { // from class: kl2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.m(view, motionEvent);
            }
        });
    }

    private void J() {
        setUpStatusBarSpacer(getStatusBarHeight());
        ab3.t0(this.p, new by1() { // from class: hl2
            @Override // defpackage.by1
            public final bf3 a(View view, bf3 bf3Var) {
                return SearchView.l(SearchView.this, view, bf3Var);
            }
        });
    }

    private void K() {
        vc3.e(this.s, new vc3.d() { // from class: gl2
            @Override // vc3.d
            public final bf3 a(View view, bf3 bf3Var, vc3.e eVar) {
                return SearchView.k(SearchView.this, view, bf3Var, eVar);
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
                    this.P.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    childAt.setImportantForAccessibility(4);
                } else {
                    Map map = this.P;
                    if (map != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(((Integer) this.P.get(childAt)).intValue());
                    }
                }
            }
        }
    }

    private void N(b bVar) {
        if (this.G == null || !this.D) {
            return;
        }
        if (bVar.equals(b.SHOWN)) {
            this.C.c();
        } else if (bVar.equals(b.HIDDEN)) {
            this.C.f();
        }
    }

    private void O(b bVar) {
        if (bVar == b.SHOWN) {
            setModalForAccessibility(true);
        } else if (bVar == b.HIDDEN) {
            setModalForAccessibility(false);
        }
    }

    private void P() {
        MaterialToolbar materialToolbar = this.s;
        if (materialToolbar == null || w(materialToolbar)) {
            return;
        }
        int defaultNavigationIconResource = getDefaultNavigationIconResource();
        if (this.G == null) {
            this.s.setNavigationIcon(defaultNavigationIconResource);
            return;
        }
        Drawable r = rh0.r(a7.b(getContext(), defaultNavigationIconResource).mutate());
        if (this.s.getNavigationIconTint() != null) {
            r.setTint(this.s.getNavigationIconTint().intValue());
        }
        rh0.m(r, getLayoutDirection());
        this.s.setNavigationIcon(new eo0(this.G.getNavigationIcon(), r));
        Q();
    }

    private void Q() {
        ImageButton d = y23.d(this.s);
        if (d == null) {
            return;
        }
        int i = this.n.getVisibility() == 0 ? 1 : 0;
        Drawable q = rh0.q(d.getDrawable());
        if (q instanceof fi0) {
            ((fi0) q).setProgress(i);
        }
        if (q instanceof eo0) {
            ((eo0) q).a(i);
        }
    }

    public static /* synthetic */ bf3 f(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, View view, bf3 bf3Var) {
        n51 f = bf3Var.f(bf3.p.e() | bf3.p.a());
        marginLayoutParams.leftMargin = i + f.a;
        marginLayoutParams.rightMargin = i2 + f.c;
        return bf3Var;
    }

    public static /* synthetic */ boolean g(SearchView searchView, View view, MotionEvent motionEvent) {
        if (!searchView.s()) {
            return false;
        }
        searchView.p();
        return false;
    }

    private Window getActivityWindow() {
        Activity a2 = q80.a(getContext());
        if (a2 == null) {
            return null;
        }
        return a2.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.G;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(y92.V);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static /* synthetic */ void h(SearchView searchView) {
        searchView.w.clearFocus();
        vc3.l(searchView.w, searchView.M);
    }

    public static /* synthetic */ void i(SearchView searchView) {
        if (searchView.w.requestFocus()) {
            searchView.w.sendAccessibilityEvent(8);
        }
        vc3.q(searchView.w, searchView.M);
    }

    public static /* synthetic */ void j(SearchView searchView, View view) {
        searchView.q();
        searchView.z();
    }

    public static /* synthetic */ bf3 k(SearchView searchView, View view, bf3 bf3Var, vc3.e eVar) {
        boolean m = vc3.m(searchView.s);
        int i = m ? eVar.c : eVar.a;
        int i2 = m ? eVar.a : eVar.c;
        n51 f = bf3Var.f(bf3.p.e() | bf3.p.a());
        searchView.s.setPadding(i + f.a, eVar.b, i2 + f.c, eVar.d);
        return bf3Var;
    }

    public static /* synthetic */ bf3 l(SearchView searchView, View view, bf3 bf3Var) {
        searchView.getClass();
        int i = bf3Var.f(bf3.p.e() | bf3.p.a()).b;
        searchView.setUpStatusBarSpacer(i);
        if (!searchView.N) {
            searchView.setStatusBarSpacerEnabledInternal(i > 0);
        }
        return bf3Var;
    }

    public static /* synthetic */ boolean m(View view, MotionEvent motionEvent) {
        return true;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z) {
        this.p.setVisibility(z ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f) {
        pj0 pj0Var = this.E;
        if (pj0Var == null || this.o == null) {
            return;
        }
        this.o.setBackgroundColor(pj0Var.c(this.L, f));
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
        return this.O.equals(b.HIDDEN) || this.O.equals(b.HIDING);
    }

    private boolean w(Toolbar toolbar) {
        return rh0.q(toolbar.getNavigationIcon()) instanceof fi0;
    }

    public void L() {
        if (this.O.equals(b.SHOWN) || this.O.equals(b.SHOWING)) {
            return;
        }
        this.B.i0();
    }

    public void R() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.H = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // defpackage.ci1
    public void a() {
        if (u()) {
            return;
        }
        kb b0 = this.B.b0();
        if (Build.VERSION.SDK_INT < 34 || this.G == null || b0 == null) {
            r();
        } else {
            this.B.x();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.A) {
            this.z.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    @Override // defpackage.ci1
    public void b(kb kbVar) {
        if (u() || this.G == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.B.o0(kbVar);
    }

    @Override // defpackage.ci1
    public void c(kb kbVar) {
        SearchBar searchBar;
        if (u() || (searchBar = this.G) == null) {
            return;
        }
        if (searchBar != null) {
            searchBar.setPlaceholderText(this.w.getText().toString());
        }
        this.B.j0(kbVar);
    }

    @Override // defpackage.ci1
    public void d() {
        if (u() || this.G == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.B.w();
    }

    wi1 getBackHelper() {
        return this.B.z();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.Behavior<SearchView> getBehavior() {
        return new Behavior();
    }

    public b getCurrentTransitionState() {
        return this.O;
    }

    protected int getDefaultNavigationIconResource() {
        return da2.b;
    }

    public EditText getEditText() {
        return this.w;
    }

    public CharSequence getHint() {
        return this.w.getHint();
    }

    public TextView getSearchPrefix() {
        return this.u;
    }

    public CharSequence getSearchPrefixText() {
        return this.u.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.H;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.w.getText();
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
        zi1.e(this);
        b currentTransitionState = getCurrentTransitionState();
        O(currentTransitionState);
        N(currentTransitionState);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setModalForAccessibility(false);
        this.C.f();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        R();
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
        this.w.post(new Runnable() { // from class: el2
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.h(SearchView.this);
            }
        });
    }

    public void q() {
        this.w.setText("");
    }

    public void r() {
        if (this.O.equals(b.HIDDEN) || this.O.equals(b.HIDING)) {
            return;
        }
        SearchBar searchBar = this.G;
        if (searchBar == null || !searchBar.isAttachedToWindow()) {
            this.B.Y();
            return;
        }
        this.G.setPlaceholderText(this.w.getText().toString());
        SearchBar searchBar2 = this.G;
        final l lVar = this.B;
        Objects.requireNonNull(lVar);
        searchBar2.post(new Runnable() { // from class: com.google.android.material.search.b
            @Override // java.lang.Runnable
            public final void run() {
                l.this.Y();
            }
        });
    }

    boolean s() {
        return this.H == 48;
    }

    public void setAnimatedNavigationIcon(boolean z) {
        this.I = z;
    }

    public void setAutoShowKeyboard(boolean z) {
        this.K = z;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        setUpBackgroundViewElevationOverlay(f);
    }

    public void setHint(CharSequence charSequence) {
        this.w.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z) {
        this.J = z;
    }

    public void setModalForAccessibility(boolean z) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z) {
            this.P = new HashMap(viewGroup.getChildCount());
        }
        M(viewGroup, z);
        if (z) {
            return;
        }
        this.P = null;
    }

    public void setOnMenuItemClickListener(Toolbar.g gVar) {
        this.s.setOnMenuItemClickListener(gVar);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.u.setText(charSequence);
        this.u.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z) {
        this.N = true;
        setStatusBarSpacerEnabledInternal(z);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.w.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z) {
        this.s.setTouchscreenBlocksFocus(z);
    }

    void setTransitionState(b bVar) {
        A(bVar, true);
    }

    public void setUseWindowInsetsController(boolean z) {
        this.M = z;
    }

    public void setVisible(boolean z) {
        boolean z2 = this.n.getVisibility() == 0;
        this.n.setVisibility(z ? 0 : 8);
        Q();
        A(z ? b.SHOWN : b.HIDDEN, z2 != z);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.G = searchBar;
        this.B.g0(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new View.OnClickListener() { // from class: il2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchView.this.L();
                }
            });
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new Runnable() { // from class: jl2
                        @Override // java.lang.Runnable
                        public final void run() {
                            SearchView.this.L();
                        }
                    });
                    this.w.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        P();
        C();
        N(getCurrentTransitionState());
    }

    public boolean t() {
        return this.I;
    }

    public boolean v() {
        return this.J;
    }

    public boolean x() {
        return this.G != null;
    }

    public void y() {
        this.w.postDelayed(new Runnable() { // from class: dl2
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.i(SearchView.this);
            }
        }, 100L);
    }

    void z() {
        if (this.K) {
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
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.search.SearchView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setHint(int i) {
        this.w.setHint(i);
    }

    public void setText(int i) {
        this.w.setText(i);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SearchView.this.x.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
