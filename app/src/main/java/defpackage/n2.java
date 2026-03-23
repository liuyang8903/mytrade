package defpackage;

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
import android.widget.TextView;
import java.util.Vector;
import net.metaquotes.common.ui.Toolbar;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class n2 extends ActionMode implements Menu, View.OnClickListener {
    private static Animation u;
    private final Context m;
    private final ActionMode.Callback n;
    private final TextView o;
    private final View p;
    private final ViewGroup q;
    private final Vector r = new Vector();
    private final boolean s;
    private final Handler t;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a implements MenuItem {
        private final Context m;
        private final int n;
        private final int o;
        private final int p;
        private CharSequence q;
        private Drawable r;
        private int s = 8;

        public a(Context context, int i, int i2, int i3, CharSequence charSequence) {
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
        public MenuItem setActionView(View view) {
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
        public MenuItem setActionView(int i) {
            return null;
        }

        @Override // android.view.MenuItem
        public MenuItem setIcon(int i) {
            Context context = this.m;
            return context == null ? this : setIcon(u42.e(context.getResources(), i, null));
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

    public n2(Context context, View view, ActionMode.Callback callback) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.t = handler;
        boolean isShown = view.isShown();
        this.s = isShown;
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(150L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        u = alphaAnimation2;
        alphaAnimation2.setDuration(150L);
        this.m = context;
        this.n = callback;
        View findViewById = view.findViewById(R.id.button_done);
        TextView textView = (TextView) view.findViewById(R.id.button_done_text);
        this.o = textView;
        View findViewById2 = view.findViewById(R.id.action_mode_left);
        this.p = findViewById2;
        this.q = findViewById2 == null ? null : (ViewGroup) findViewById2.findViewById(R.id.action_buttons);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        if (textView != null) {
            textView.setText((CharSequence) null);
        }
        if (callback != null) {
            handler.postDelayed(new Runnable() { // from class: l2
                @Override // java.lang.Runnable
                public final void run() {
                    n2.this.e();
                }
            }, 0L);
        }
        if (findViewById2 == null || !isShown) {
            return;
        }
        findViewById2.setAnimation(alphaAnimation);
    }

    private void c() {
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        for (int i = 0; i < this.r.size(); i++) {
            MenuItem menuItem = (MenuItem) this.r.get(i);
            if (menuItem != null) {
                Toolbar.d(this.m, this.q, menuItem, menuItem.getIcon(), menuItem.getItemId(), this, R.drawable.customtitle_icon);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.p.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        View view = this.p;
        if (view != null) {
            view.setVisibility(0);
        }
        clear();
        this.n.onCreateActionMode(this, this);
        c();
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
    public SubMenu addSubMenu(CharSequence charSequence) {
        return null;
    }

    @Override // android.view.Menu
    public void clear() {
        this.r.clear();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            if (this.r.get(i2) != null && ((a) this.r.get(i2)).getItemId() == i) {
                return (MenuItem) this.r.get(i2);
            }
        }
        return null;
    }

    @Override // android.view.ActionMode
    public void finish() {
        View view = this.p;
        if (view != null) {
            if (this.s) {
                this.t.postDelayed(new Runnable() { // from class: k2
                    @Override // java.lang.Runnable
                    public final void run() {
                        n2.this.d();
                    }
                }, u.getDuration());
                this.p.setAnimation(u);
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
        if (i < this.r.size()) {
            return (MenuItem) this.r.get(i);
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
        TextView textView = this.o;
        return textView == null ? "" : textView.getText();
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        for (int i = 0; i < this.r.size(); i++) {
            if (this.r.get(i) != null && ((a) this.r.get(i)).isVisible()) {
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
            c();
        }
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MenuItem findItem;
        if (view != null && view.getId() == R.id.button_done) {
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
        if (i < this.r.size()) {
            this.r.remove(i);
        }
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.o;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.view.Menu
    public int size() {
        return this.r.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return add(this.m.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return null;
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        this.r.add(new a(this.m, i, i2, i3, charSequence));
        return (MenuItem) this.r.lastElement();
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
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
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
