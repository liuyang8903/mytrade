package net.metaquotes.common.ui;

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
import defpackage.c70;
import defpackage.ce1;
import defpackage.f53;
import defpackage.h90;
import defpackage.n2;
import defpackage.of1;
import defpackage.ro0;
import defpackage.sv1;
import defpackage.u10;
import net.metaquotes.common.ui.Toolbar;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class Toolbar extends FrameLayout {
    protected static final int w = (int) (of1.a() * 52.0f);
    private ImageView m;
    private View n;
    private View o;
    private ImageView p;
    private sv1 q;
    private ce1 r;
    private u10 s;
    protected ActionMode t;
    private View.OnClickListener u;
    private ViewGroup v;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements View.OnClickListener {
        final /* synthetic */ MenuItem m;

        a(MenuItem menuItem) {
            this.m = menuItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.l(this.m);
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
            Toolbar.this.l(this.m);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements f53.a {
        final /* synthetic */ h90 a;

        c(h90 h90Var) {
            this.a = h90Var;
        }

        @Override // f53.a
        public void a(int i) {
            Object item = this.a.getItem(i);
            if (item instanceof MenuItem) {
                MenuItem menuItem = (MenuItem) item;
                if (menuItem.isEnabled()) {
                    Toolbar.this.l(menuItem);
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements View.OnLongClickListener {
        final /* synthetic */ RelativeLayout m;
        final /* synthetic */ Context n;
        final /* synthetic */ MenuItem o;

        d(RelativeLayout relativeLayout, Context context, MenuItem menuItem) {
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e extends n2 {
        e(Context context, View view, ActionMode.Callback callback) {
            super(context, view, callback);
        }

        @Override // defpackage.n2, android.view.ActionMode
        public void finish() {
            Toolbar.this.t = null;
            super.finish();
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h(context);
    }

    public static void d(Context context, ViewGroup viewGroup, MenuItem menuItem, Drawable drawable, int i, View.OnClickListener onClickListener, int i2) {
        if (drawable == null) {
            return;
        }
        ImageView imageView = new ImageView(context);
        View actionView = menuItem == null ? null : menuItem.getActionView();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        if (viewGroup == null) {
            return;
        }
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(w, -1));
        relativeLayout.setGravity(17);
        if (menuItem == null || menuItem.isEnabled()) {
            relativeLayout.setOnClickListener(onClickListener);
            relativeLayout.setBackgroundResource(i2);
        }
        if (menuItem != null) {
            relativeLayout.setOnLongClickListener(new d(relativeLayout, context, menuItem));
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

    private int f(int i, int i2) {
        int measuredWidth = getMeasuredWidth();
        if (measuredWidth == 0) {
            return i2;
        }
        int i3 = measuredWidth / w;
        if (i3 > 0 && i3 != i) {
            i3--;
        }
        return Math.min(i2, i3);
    }

    private void h(Context context) {
        View.inflate(context, R.layout.toolbar, this);
        this.o = findViewById(R.id.action_bar_phone);
        this.n = findViewById(R.id.actionbar_back);
        this.m = (ImageView) findViewById(R.id.actionbar_back_icon);
        this.p = (ImageView) findViewById(R.id.actionbar_back_right_image);
        this.s = new u10(context);
        setBackgroundResource(R.drawable.actionbar_background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(h90 h90Var, f53.a aVar, View view) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        f53 f53Var = new f53(context);
        f53Var.a(h90Var);
        f53Var.b(aVar);
        int b2 = (int) of1.b(8.0f);
        View findViewById = findViewById(R.id.menu_other_left_button);
        this.q.a(f53Var, findViewById, -b2, b2 - findViewById.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(MenuItem menuItem) {
        ce1 ce1Var = this.r;
        if (ce1Var != null) {
            ce1Var.a(menuItem);
        }
    }

    protected void c(Context context, ViewGroup viewGroup, MenuItem menuItem, Drawable drawable, int i, View.OnClickListener onClickListener) {
        d(context, viewGroup, menuItem, drawable, i, onClickListener, R.drawable.customtitle_icon);
    }

    protected void e(MenuItem menuItem, CharSequence charSequence, int i, View.OnClickListener onClickListener) {
        ViewGroup menuLayout;
        if (TextUtils.isEmpty(charSequence) || (menuLayout = getMenuLayout()) == null) {
            return;
        }
        RobotoTextView robotoTextView = (RobotoTextView) LayoutInflater.from(getContext()).inflate(R.layout.menu_title, (ViewGroup) null, false);
        robotoTextView.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        if (menuItem != null) {
            boolean isEnabled = menuItem.isEnabled();
            if (isEnabled) {
                robotoTextView.setId(i);
                robotoTextView.setOnClickListener(onClickListener);
            }
            robotoTextView.setEnabled(isEnabled);
        }
        robotoTextView.setText(charSequence);
        robotoTextView.setTypeface(ro0.a(1, getContext()));
        menuLayout.addView(robotoTextView);
    }

    public void g() {
        setVisibility(8);
    }

    protected ViewGroup getMenuLayout() {
        ViewGroup viewGroup = this.v;
        if (viewGroup != null) {
            return viewGroup;
        }
        try {
            return (ViewGroup) getCustomView().findViewById(R.id.left_menu);
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public View.OnClickListener getOnBackListener() {
        return this.u;
    }

    protected TextView getSubTitleView() {
        try {
            return (TextView) getCustomView().findViewById(R.id.left_subtitle);
        } catch (NullPointerException unused) {
            return null;
        }
    }

    protected TextView getTitleView() {
        try {
            return (TextView) getCustomView().findViewById(R.id.left_title);
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public void i(boolean z) {
        if (this.m == null) {
            return;
        }
        if (!of1.j()) {
            if (z) {
                this.m.setImageDrawable(this.s.d(R.drawable.ic_navigation));
                return;
            }
            Drawable d2 = this.s.d(R.drawable.ic_toolbar_back);
            d2.setAutoMirrored(true);
            this.m.setImageDrawable(d2);
            return;
        }
        if (z) {
            this.m.setVisibility(4);
            this.n.setClickable(false);
            this.n.setEnabled(false);
        } else {
            this.m.setVisibility(0);
            this.n.setClickable(true);
            this.n.setEnabled(true);
        }
    }

    public void k(Menu menu, MenuInflater menuInflater) {
        ViewGroup menuLayout = getMenuLayout();
        if (menuLayout != null) {
            menuLayout.removeAllViewsInLayout();
        }
        if (menu == null || menuLayout == null) {
            return;
        }
        menuLayout.setVisibility(menu.size() == 0 ? 8 : 0);
        int f = f(menu.size(), 5);
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= Math.min(f, menu.size())) {
                i = -1;
                break;
            }
            MenuItem item = menu.getItem(i);
            if (item != null) {
                Drawable icon = item.getIcon();
                if (icon == null) {
                    if (item.getTitle() != null) {
                        if (z) {
                            break;
                        } else {
                            e(item, item.getTitle(), item.getItemId(), new b(item));
                        }
                    } else {
                        continue;
                    }
                } else {
                    c(getContext(), getMenuLayout(), item, icon, item.getItemId(), new a(item));
                    z = true;
                }
            }
            i++;
        }
        menuLayout.setVisibility(menu.size() > 0 ? 0 : 8);
        if (i >= 0) {
            f = i;
        }
        if (menu.size() > f) {
            final h90 h90Var = new h90(getContext());
            h90Var.a(menu, f);
            final c cVar = new c(h90Var);
            c(getContext(), getMenuLayout(), null, new u10(getContext()).d(R.drawable.ic_menu_more), R.id.menu_other_left_button, new View.OnClickListener() { // from class: eq2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Toolbar.this.j(h90Var, cVar, view);
                }
            });
        }
    }

    public void m(String str, int i) {
        TextView subTitleView = getSubTitleView();
        if (subTitleView != null) {
            subTitleView.setText(str);
            if (!of1.j()) {
                subTitleView.setTextSize(1, i);
            }
            subTitleView.setVisibility(str != null ? 0 : 8);
        }
    }

    public void n(String str, int i) {
        TextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setText(str);
            if (!of1.j()) {
                titleView.setTextSize(1, i);
            }
            setTitleColor(R.color.nav_bar_text);
        }
    }

    public void o() {
        setVisibility(0);
    }

    public void setLeftPartVisible(boolean z) {
        View view = this.o;
        if (view == null) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
    }

    public void setMenuLayout(ViewGroup viewGroup) {
        this.v = viewGroup;
    }

    public void setMenuProvider(ce1 ce1Var) {
        this.r = ce1Var;
    }

    public void setOnBackListener(View.OnClickListener onClickListener) {
        this.u = onClickListener;
        View view = this.n;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public void setPopupManager(sv1 sv1Var) {
        this.q = sv1Var;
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
        ImageView imageView = (ImageView) getCustomView().findViewById(R.id.actionbar_back_icon);
        if (imageView != null) {
            imageView.setColorFilter(c70.c(imageView.getContext(), i));
        }
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        ActionMode actionMode = this.t;
        if (actionMode != null) {
            actionMode.finish();
        }
        e eVar = new e(getContext(), this, callback);
        this.t = eVar;
        return eVar;
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        h(context);
    }

    protected View getCustomView() {
        return this;
    }
}
