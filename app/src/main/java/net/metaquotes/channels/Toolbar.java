package net.metaquotes.channels;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import defpackage.c12;
import defpackage.c70;
import defpackage.ce1;
import defpackage.dx0;
import defpackage.i90;
import defpackage.p12;
import defpackage.pf1;
import defpackage.qo0;
import defpackage.t92;
import defpackage.tv1;
import defpackage.u02;
import defpackage.uo2;
import defpackage.v10;
import net.metaquotes.channels.Toolbar;
import net.metaquotes.channels.m2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class Toolbar extends FrameLayout {
    protected static final int x = (int) (pf1.a() * 52.0f);
    private ImageView m;
    private View n;
    private ImageView o;
    private View p;
    private v10 q;
    private View.OnClickListener r;
    private tv1 s;
    private ce1 t;
    private t92 u;
    private i90 v;
    private ActionMode w;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends net.metaquotes.channels.a {
        a(Context context, Toolbar toolbar, ActionMode.Callback callback) {
            super(context, toolbar, callback);
        }

        @Override // net.metaquotes.channels.a, android.view.ActionMode
        public void finish() {
            Toolbar.this.w = null;
            super.finish();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements View.OnClickListener {
        final /* synthetic */ MenuItem m;

        b(MenuItem menuItem) {
            this.m = menuItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.q(this.m);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements View.OnClickListener {
        final /* synthetic */ MenuItem m;

        c(MenuItem menuItem) {
            this.m = menuItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.q(this.m);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements m2.a {
        d() {
        }

        @Override // net.metaquotes.channels.m2.a
        public void a(int i) {
            if (Toolbar.this.v == null) {
                return;
            }
            Object item = Toolbar.this.v.getItem(i);
            if (item instanceof MenuItem) {
                MenuItem menuItem = (MenuItem) item;
                if (menuItem.isEnabled()) {
                    Toolbar.this.q(menuItem);
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements View.OnLongClickListener {
        final /* synthetic */ RelativeLayout m;
        final /* synthetic */ Context n;
        final /* synthetic */ MenuItem o;

        e(RelativeLayout relativeLayout, Context context, MenuItem menuItem) {
            this.m = relativeLayout;
            this.n = context;
            this.o = menuItem;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            int[] iArr = new int[2];
            this.m.getLocationInWindow(iArr);
            Toast makeText = Toast.makeText(this.n, this.o.getTitle(), 0);
            makeText.setGravity(51, iArr[0], iArr[1] + this.m.getHeight());
            try {
                makeText.show();
            } catch (NullPointerException unused) {
            }
            return true;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k(context);
    }

    public static /* synthetic */ void a(dx0 dx0Var, View view) {
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    protected static void g(Context context, ViewGroup viewGroup, MenuItem menuItem, Drawable drawable, int i, View.OnClickListener onClickListener, int i2) {
        if (drawable == null) {
            return;
        }
        ImageView imageView = new ImageView(context);
        View actionView = menuItem == null ? null : menuItem.getActionView();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        if (viewGroup == null) {
            return;
        }
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(x, -1));
        relativeLayout.setGravity(17);
        if (menuItem == null || menuItem.isEnabled()) {
            relativeLayout.setOnClickListener(onClickListener);
            relativeLayout.setBackgroundResource(i2);
        }
        if (menuItem != null) {
            relativeLayout.setOnLongClickListener(new e(relativeLayout, context, menuItem));
        }
        relativeLayout.setId(i);
        imageView.setImageDrawable(drawable);
        imageView.setEnabled(menuItem == null || menuItem.isEnabled());
        if (actionView != null) {
            relativeLayout.addView(actionView);
        } else {
            relativeLayout.addView(imageView);
        }
        viewGroup.addView(relativeLayout);
    }

    private int i(int i, int i2) {
        int measuredWidth = getMeasuredWidth();
        if (measuredWidth == 0) {
            return i2;
        }
        int i3 = measuredWidth / x;
        if (i3 > 0 && i3 != i) {
            i3--;
        }
        return Math.min(i2, i3);
    }

    private void k(Context context) {
        View.inflate(context, p12.c0, this).findViewById(c12.d).setVisibility(8);
        this.p = findViewById(c12.a);
        this.o = (ImageView) findViewById(c12.h);
        this.n = findViewById(c12.f);
        this.m = (ImageView) findViewById(c12.g);
        this.q = new v10(context);
        setBackgroundResource(u02.a);
    }

    private boolean n() {
        t92 t92Var = this.u;
        if (t92Var == null) {
            return false;
        }
        return t92Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(m2.a aVar, View view) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        m2 m2Var = new m2(context);
        m2Var.a(this.v);
        m2Var.b(aVar);
        View findViewById = findViewById(c12.v2);
        int i = -((int) pf1.b(8.0f));
        int height = i - findViewById.getHeight();
        tv1 tv1Var = this.s;
        if (tv1Var != null) {
            tv1Var.a(m2Var, findViewById, i, height);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(MenuItem menuItem) {
        ce1 ce1Var = this.t;
        if (ce1Var != null) {
            ce1Var.a(menuItem);
        }
    }

    protected void f(Context context, ViewGroup viewGroup, MenuItem menuItem, Drawable drawable, int i, View.OnClickListener onClickListener) {
        g(context, viewGroup, menuItem, drawable, i, onClickListener, u02.f);
    }

    protected ViewGroup getMenuLayout() {
        try {
            return (ViewGroup) getCustomView().findViewById(c12.S1);
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public View.OnClickListener getOnBackListener() {
        return this.r;
    }

    protected TextView getSubTitleView() {
        try {
            return (TextView) getCustomView().findViewById(c12.U1);
        } catch (NullPointerException unused) {
            return null;
        }
    }

    protected TextView getTitleView() {
        try {
            return (TextView) getCustomView().findViewById(c12.V1);
        } catch (NullPointerException unused) {
            return null;
        }
    }

    protected void h(MenuItem menuItem, CharSequence charSequence, int i, View.OnClickListener onClickListener) {
        ViewGroup menuLayout;
        if (TextUtils.isEmpty(charSequence) || (menuLayout = getMenuLayout()) == null) {
            return;
        }
        TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(p12.I, (ViewGroup) null, false);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        if (menuItem != null) {
            boolean isEnabled = menuItem.isEnabled();
            if (isEnabled) {
                textView.setId(i);
                textView.setOnClickListener(onClickListener);
            }
            textView.setEnabled(isEnabled);
        }
        textView.setText(charSequence);
        textView.setTypeface(qo0.a(1, getContext()));
        menuLayout.addView(textView);
    }

    public void j() {
        this.o.setVisibility(8);
    }

    public void l(boolean z) {
        if (this.m == null) {
            return;
        }
        if (n()) {
            if (z) {
                this.m.setVisibility(8);
                this.n.setClickable(false);
                return;
            } else {
                this.m.setVisibility(0);
                this.n.setClickable(true);
                return;
            }
        }
        if (z) {
            this.m.setImageDrawable(this.q.c(u02.A));
            return;
        }
        Drawable c2 = this.q.c(u02.S);
        c2.setAutoMirrored(true);
        this.m.setImageDrawable(c2);
    }

    public boolean m() {
        return getVisibility() == 0;
    }

    public void p(Menu menu, MenuInflater menuInflater) {
        ViewGroup menuLayout = getMenuLayout();
        if (menuLayout != null) {
            menuLayout.removeAllViewsInLayout();
        }
        if (menu == null || menuLayout == null) {
            return;
        }
        menuLayout.setVisibility(menu.size() == 0 ? 8 : 0);
        int i = i(menu.size(), 5);
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= Math.min(i, menu.size())) {
                i2 = -1;
                break;
            }
            MenuItem item = menu.getItem(i2);
            if (item != null) {
                Drawable icon = item.getIcon();
                if (icon == null) {
                    if (item.getTitle() != null) {
                        if (z) {
                            break;
                        } else {
                            h(item, item.getTitle(), item.getItemId(), new c(item));
                        }
                    } else {
                        continue;
                    }
                } else {
                    f(getContext(), getMenuLayout(), item, icon, item.getItemId(), new b(item));
                    z = true;
                }
            }
            i2++;
        }
        menuLayout.setVisibility(menu.size() > 0 ? 0 : 8);
        if (i2 >= 0) {
            i = i2;
        }
        if (menu.size() > i) {
            if (this.v == null) {
                this.v = new i90(getContext());
            }
            this.v.a(menu, i);
            final d dVar = new d();
            f(getContext(), getMenuLayout(), null, new v10(getContext()).c(u02.y), c12.v2, new View.OnClickListener() { // from class: dq2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Toolbar.this.o(dVar, view);
                }
            });
        }
    }

    public void r(Drawable drawable, final dx0 dx0Var) {
        if (drawable == null) {
            j();
            return;
        }
        this.o.setVisibility(0);
        this.o.setImageDrawable(drawable);
        this.o.setOnClickListener(new View.OnClickListener() { // from class: gq2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Toolbar.a(dx0.this, view);
            }
        });
    }

    public void s(String str, int i) {
        TextView subTitleView = getSubTitleView();
        if (subTitleView != null) {
            subTitleView.setText(str);
            if (!n()) {
                subTitleView.setTextSize(1, i);
            }
            subTitleView.setVisibility(str != null ? 0 : 8);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
    }

    public void setLeftPartVisible(boolean z) {
        View view = this.p;
        if (view == null) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
    }

    public void setMenuProvider(ce1 ce1Var) {
        this.t = ce1Var;
    }

    public void setOnBackListener(View.OnClickListener onClickListener) {
        this.r = onClickListener;
        View view = this.n;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public void setPopupManager(tv1 tv1Var) {
        this.s = tv1Var;
    }

    public void setScreenManager(t92 t92Var) {
        this.u = t92Var;
    }

    public void setSubTitleColor(int i) {
        TextView subTitleView = getSubTitleView();
        if (subTitleView != null) {
            subTitleView.setTextColor(c70.c(subTitleView.getContext(), i));
        }
    }

    public void setTitleColor(int i) {
        TextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setTextColor(c70.c(titleView.getContext(), i));
        }
        ImageView imageView = (ImageView) getCustomView().findViewById(c12.g);
        if (imageView != null) {
            imageView.setColorFilter(c70.c(imageView.getContext(), i));
        }
    }

    public void setTitleDrawable(Integer num) {
        TextView titleView = getTitleView();
        if (titleView != null) {
            uo2.a(titleView, num);
        }
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        ActionMode actionMode = this.w;
        if (actionMode != null) {
            actionMode.finish();
        }
        a aVar = new a(getContext(), this, callback);
        this.w = aVar;
        return aVar;
    }

    public void t(String str, int i) {
        TextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setText(str);
            if (n()) {
                return;
            }
            titleView.setTextSize(1, i);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k(context);
    }

    protected View getCustomView() {
        return this;
    }
}
