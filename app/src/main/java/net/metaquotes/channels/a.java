package net.metaquotes.channels;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.c12;
import defpackage.u02;
import java.util.Vector;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a extends ActionMode implements Menu, View.OnClickListener {
    private final Context m;
    private final ActionMode.Callback n;
    private final ImageView o;
    private final TextView p;
    private final View q;
    private final ViewGroup r;
    private final Vector s = new Vector();
    private Animation t;
    private final boolean u;
    private final Handler v;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: net.metaquotes.channels.a$a, reason: collision with other inner class name */
    class RunnableC0126a implements Runnable {
        RunnableC0126a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.q != null) {
                a.this.q.setVisibility(0);
            }
            a.this.clear();
            ActionMode.Callback callback = a.this.n;
            a aVar = a.this;
            callback.onCreateActionMode(aVar, aVar);
            a.this.d();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.q.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c implements MenuItem {
        private Context m;
        private final int n;
        private final int o;
        private final int p;
        private CharSequence q;
        private Drawable r;
        private int s = 8;

        public c(Context context, int i, int i2, int i3, CharSequence charSequence) {
            this.m = context;
            this.n = i2;
            this.o = i;
            this.p = i3;
            this.q = charSequence;
        }

        @Override // android.view.MenuItem
        public boolean collapseActionView() {
            return false;
        }

        @Override // android.view.MenuItem
        public boolean expandActionView() {
            return false;
        }

        @Override // android.view.MenuItem
        public ActionProvider getActionProvider() {
            return null;
        }

        @Override // android.view.MenuItem
        public View getActionView() {
            return null;
        }

        @Override // android.view.MenuItem
        public char getAlphabeticShortcut() {
            return (char) 0;
        }

        @Override // android.view.MenuItem
        public int getGroupId() {
            return this.o;
        }

        @Override // android.view.MenuItem
        public Drawable getIcon() {
            return this.r;
        }

        @Override // android.view.MenuItem
        public Intent getIntent() {
            return null;
        }

        @Override // android.view.MenuItem
        public int getItemId() {
            return this.n;
        }

        @Override // android.view.MenuItem
        public ContextMenu.ContextMenuInfo getMenuInfo() {
            return null;
        }

        @Override // android.view.MenuItem
        public char getNumericShortcut() {
            return (char) 0;
        }

        @Override // android.view.MenuItem
        public int getOrder() {
            return this.p;
        }

        @Override // android.view.MenuItem
        public SubMenu getSubMenu() {
            return null;
        }

        @Override // android.view.MenuItem
        public CharSequence getTitle() {
            return this.q;
        }

        @Override // android.view.MenuItem
        public CharSequence getTitleCondensed() {
            return null;
        }

        @Override // android.view.MenuItem
        public boolean hasSubMenu() {
            return false;
        }

        @Override // android.view.MenuItem
        public boolean isActionViewExpanded() {
            return false;
        }

        @Override // android.view.MenuItem
        public boolean isCheckable() {
            return (this.s & 1) != 0;
        }

        @Override // android.view.MenuItem
        public boolean isChecked() {
            return (this.s & 2) != 0;
        }

        @Override // android.view.MenuItem
        public boolean isEnabled() {
            return (this.s & 8) != 0;
        }

        @Override // android.view.MenuItem
        public boolean isVisible() {
            return (this.s & 4) == 0;
        }

        @Override // android.view.MenuItem
        public MenuItem setActionProvider(ActionProvider actionProvider) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setActionView(int i) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setAlphabeticShortcut(char c) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setCheckable(boolean z) {
            this.s = (z ? 1 : 0) | (this.s & (-2));
            return this;
        }

        @Override // android.view.MenuItem
        public MenuItem setChecked(boolean z) {
            this.s = (z ? 2 : 0) | (this.s & (-3));
            return this;
        }

        @Override // android.view.MenuItem
        public MenuItem setEnabled(boolean z) {
            this.s = (z ? 8 : 0) | (this.s & (-9));
            return this;
        }

        @Override // android.view.MenuItem
        public MenuItem setIcon(Drawable drawable) {
            this.r = drawable;
            return this;
        }

        @Override // android.view.MenuItem
        public MenuItem setIntent(Intent intent) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setNumericShortcut(char c) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setShortcut(char c, char c2) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setShowAsActionFlags(int i) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setTitle(CharSequence charSequence) {
            this.q = charSequence;
            return this;
        }

        @Override // android.view.MenuItem
        public MenuItem setTitleCondensed(CharSequence charSequence) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setVisible(boolean z) {
            this.s = (z ? 0 : 4) | (this.s & (-5));
            return this;
        }

        @Override // android.view.MenuItem
        public MenuItem setActionView(View view) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setIcon(int i) {
            Context context = this.m;
            return context == null ? this : setIcon(context.getResources().getDrawable(i));
        }

        @Override // android.view.MenuItem
        public MenuItem setTitle(int i) {
            Context context = this.m;
            return context == null ? this : setTitle(context.getString(i));
        }

        @Override // android.view.MenuItem
        public void setShowAsAction(int i) {
        }
    }

    public a(Context context, Toolbar toolbar, ActionMode.Callback callback) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.v = handler;
        boolean m = toolbar.m();
        this.u = m;
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.t = alphaAnimation;
        alphaAnimation.setDuration(150L);
        this.m = context;
        this.n = callback;
        ImageView imageView = (ImageView) toolbar.findViewById(c12.I);
        this.o = imageView;
        TextView textView = (TextView) toolbar.findViewById(c12.J);
        this.p = textView;
        View findViewById = toolbar.findViewById(c12.d);
        this.q = findViewById;
        this.r = findViewById == null ? null : (ViewGroup) findViewById.findViewById(c12.b);
        if (imageView != null) {
            imageView.setOnClickListener(this);
            textView.setText((CharSequence) null);
        }
        if (callback != null) {
            handler.postDelayed(new RunnableC0126a(), 0L);
        }
        if (findViewById == null || !m) {
            return;
        }
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation2.setDuration(150L);
        findViewById.setAnimation(alphaAnimation2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        ViewGroup viewGroup = this.r;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        for (int i = 0; i < this.s.size(); i++) {
            MenuItem menuItem = (MenuItem) this.s.get(i);
            if (menuItem != null) {
                Toolbar.g(this.m, this.r, menuItem, menuItem.getIcon(), menuItem.getItemId(), this, u02.f);
            }
        }
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return add(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        return 0;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return null;
    }

    @Override // android.view.Menu
    public void clear() {
        this.s.clear();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            if (this.s.get(i2) != null && ((c) this.s.get(i2)).getItemId() == i) {
                return (MenuItem) this.s.get(i2);
            }
        }
        return null;
    }

    @Override // android.view.ActionMode
    public void finish() {
        View view = this.q;
        if (view != null) {
            if (this.u) {
                this.v.postDelayed(new b(), this.t.getDuration());
                this.q.setAnimation(this.t);
            } else {
                view.setVisibility(8);
            }
        }
        ActionMode.Callback callback = this.n;
        if (callback != null) {
            callback.onDestroyActionMode(this);
        }
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        if (i < this.s.size()) {
            return (MenuItem) this.s.get(i);
        }
        return null;
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return null;
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return null;
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        TextView textView = this.p;
        return textView != null ? textView.getText() : "";
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        for (int i = 0; i < this.s.size(); i++) {
            if (this.s.get(i) != null && ((c) this.s.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        ActionMode.Callback callback = this.n;
        if (callback != null) {
            callback.onPrepareActionMode(this, this);
            d();
        }
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MenuItem findItem;
        if (view != null && view.getId() == c12.I) {
            finish();
        } else {
            if (this.n == null || view == null || (findItem = findItem(view.getId())) == null) {
                return;
            }
            this.n.onActionItemClicked(this, findItem);
        }
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return false;
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return false;
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        if (i < this.s.size()) {
            this.s.remove(i);
        }
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.p;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.view.Menu
    public int size() {
        return this.s.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return add(this.m.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return null;
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        this.s.add(new c(this.m, i, i2, i3, charSequence));
        return (MenuItem) this.s.lastElement();
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return null;
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        Resources resources = this.m.getResources();
        if (resources != null) {
            setTitle(resources.getString(i));
        }
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return null;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return add(i, i2, i3, this.m.getString(i4));
    }

    @Override // android.view.Menu
    public void close() {
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return this;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
    }
}
