package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import defpackage.d12;
import defpackage.ix2;
import defpackage.j1;
import defpackage.jf2;
import defpackage.o2;
import defpackage.q02;
import defpackage.q12;
import defpackage.v22;
import defpackage.y12;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {
    boolean A;
    int B;
    private boolean C;
    private int D;
    final f m;
    private final g n;
    private final View o;
    private final Drawable p;
    final FrameLayout q;
    private final ImageView r;
    final FrameLayout s;
    private final ImageView t;
    private final int u;
    o2 v;
    final DataSetObserver w;
    private final ViewTreeObserver.OnGlobalLayoutListener x;
    private ListPopupWindow y;
    PopupWindow.OnDismissListener z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class InnerLayout extends LinearLayout {
        private static final int[] m = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            e0 u = e0.u(context, attributeSet, m);
            setBackgroundDrawable(u.g(0));
            u.x();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.m.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.m.notifyDataSetInvalidated();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ActivityChooserView.this.b()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().h();
                o2 o2Var = ActivityChooserView.this.v;
                if (o2Var != null) {
                    o2Var.j(true);
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends View.AccessibilityDelegate {
        c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            j1.V0(accessibilityNodeInfo).l0(true);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d extends t {
        d(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.t
        public jf2 b() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // androidx.appcompat.widget.t
        protected boolean c() {
            ActivityChooserView.this.c();
            return true;
        }

        @Override // androidx.appcompat.widget.t
        protected boolean d() {
            ActivityChooserView.this.a();
            return true;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.e();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class f extends BaseAdapter {
        private int m = 4;
        private boolean n;
        private boolean o;
        private boolean p;

        f() {
        }

        public int a() {
            throw null;
        }

        public androidx.appcompat.widget.c c() {
            return null;
        }

        public ResolveInfo d() {
            throw null;
        }

        public int f() {
            throw null;
        }

        public boolean g() {
            return this.n;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            throw null;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (this.n) {
                throw null;
            }
            throw null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (this.p && i == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View inflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(q12.f, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(d12.S)).setText(ActivityChooserView.this.getContext().getString(y12.b));
                return inflate;
            }
            if (view == null || view.getId() != d12.x) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(q12.f, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(d12.v);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(d12.S)).setText(resolveInfo.loadLabel(packageManager));
            if (this.n && i == 0 && this.o) {
                view.setActivated(true);
                return view;
            }
            view.setActivated(false);
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        public void h(androidx.appcompat.widget.c cVar) {
            ActivityChooserView.this.m.c();
            notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        g() {
        }

        private void a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.z;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.s) {
                activityChooserView.a();
                ActivityChooserView.this.m.d();
                ActivityChooserView.this.m.c();
                throw null;
            }
            if (view != activityChooserView.q) {
                throw new IllegalArgumentException();
            }
            activityChooserView.A = false;
            activityChooserView.d(activityChooserView.B);
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            a();
            o2 o2Var = ActivityChooserView.this.v;
            if (o2Var != null) {
                o2Var.j(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            int itemViewType = ((f) adapterView.getAdapter()).getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.d(Integer.MAX_VALUE);
                return;
            }
            ActivityChooserView.this.a();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (!activityChooserView.A) {
                activityChooserView.m.g();
                ActivityChooserView.this.m.c();
                throw null;
            }
            if (i <= 0) {
                return;
            }
            activityChooserView.m.c();
            throw null;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.s) {
                throw new IllegalArgumentException();
            }
            if (activityChooserView.m.getCount() > 0) {
                ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                activityChooserView2.A = true;
                activityChooserView2.d(activityChooserView2.B);
            }
            return true;
        }
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean a() {
        if (!b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.x);
        return true;
    }

    public boolean b() {
        return getListPopupWindow().a();
    }

    public boolean c() {
        if (b() || !this.C) {
            return false;
        }
        this.A = false;
        d(this.B);
        return true;
    }

    void d(int i) {
        this.m.c();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    void e() {
        if (this.m.getCount() > 0) {
            this.q.setEnabled(true);
        } else {
            this.q.setEnabled(false);
        }
        int a2 = this.m.a();
        int f2 = this.m.f();
        if (a2 == 1 || (a2 > 1 && f2 > 0)) {
            this.s.setVisibility(0);
            ResolveInfo d2 = this.m.d();
            PackageManager packageManager = getContext().getPackageManager();
            this.t.setImageDrawable(d2.loadIcon(packageManager));
            if (this.D != 0) {
                this.s.setContentDescription(getContext().getString(this.D, d2.loadLabel(packageManager)));
            }
        } else {
            this.s.setVisibility(8);
        }
        if (this.s.getVisibility() == 0) {
            this.o.setBackgroundDrawable(this.p);
        } else {
            this.o.setBackgroundDrawable(null);
        }
    }

    public androidx.appcompat.widget.c getDataModel() {
        this.m.c();
        return null;
    }

    ListPopupWindow getListPopupWindow() {
        if (this.y == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext());
            this.y = listPopupWindow;
            listPopupWindow.p(this.m);
            this.y.D(this);
            this.y.J(true);
            this.y.L(this.n);
            this.y.K(this.n);
        }
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.m.c();
        this.C = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.m.c();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.x);
        }
        if (b()) {
            a();
        }
        this.C = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.o.layout(0, 0, i3 - i, i4 - i2);
        if (b()) {
            return;
        }
        a();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        View view = this.o;
        if (this.s.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(androidx.appcompat.widget.c cVar) {
        this.m.h(cVar);
        if (b()) {
            a();
            c();
        }
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.D = i;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.r.setContentDescription(getContext().getString(i));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.r.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i) {
        this.B = i;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.z = onDismissListener;
    }

    public void setProvider(o2 o2Var) {
        this.v = o2Var;
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w = new a();
        this.x = new b();
        this.B = 4;
        int[] iArr = v22.E;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        ix2.o0(this, context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        this.B = obtainStyledAttributes.getInt(v22.G, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(v22.F);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(q12.e, (ViewGroup) this, true);
        g gVar = new g();
        this.n = gVar;
        View findViewById = findViewById(d12.j);
        this.o = findViewById;
        this.p = findViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(d12.r);
        this.s = frameLayout;
        frameLayout.setOnClickListener(gVar);
        frameLayout.setOnLongClickListener(gVar);
        int i2 = d12.w;
        this.t = (ImageView) frameLayout.findViewById(i2);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(d12.t);
        frameLayout2.setOnClickListener(gVar);
        frameLayout2.setAccessibilityDelegate(new c());
        frameLayout2.setOnTouchListener(new d(frameLayout2));
        this.q = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(i2);
        this.r = imageView;
        imageView.setImageDrawable(drawable);
        f fVar = new f();
        this.m = fVar;
        fVar.registerDataSetObserver(new e());
        Resources resources = context.getResources();
        this.u = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(q02.b));
    }
}
