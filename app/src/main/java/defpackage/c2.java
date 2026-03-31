package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import okio.internal.Buffer;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class c2 implements aw2 {
    private CharSequence A;
    private final int m;
    private final int n;
    private final int o;
    private CharSequence p;
    private CharSequence q;
    private Intent r;
    private char s;
    private char u;
    private Drawable w;
    private Context x;
    private MenuItem.OnMenuItemClickListener y;
    private CharSequence z;
    private int t = Buffer.SEGMENTING_THRESHOLD;
    private int v = Buffer.SEGMENTING_THRESHOLD;
    private ColorStateList B = null;
    private PorterDuff.Mode C = null;
    private boolean D = false;
    private boolean E = false;
    private int F = 16;

    public c2(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.x = context;
        this.m = i2;
        this.n = i;
        this.o = i4;
        this.p = charSequence;
    }

    private void c() {
        Drawable drawable = this.w;
        if (drawable != null) {
            if (this.D || this.E) {
                Drawable r = rh0.r(drawable);
                this.w = r;
                Drawable mutate = r.mutate();
                this.w = mutate;
                if (this.D) {
                    rh0.o(mutate, this.B);
                }
                if (this.E) {
                    rh0.p(this.w, this.C);
                }
            }
        }
    }

    @Override // defpackage.aw2
    public aw2 a(h2 h2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.aw2
    public h2 b() {
        return null;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public aw2 setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.aw2, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public aw2 setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public aw2 setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.v;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.u;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.z;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.n;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.w;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.B;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.r;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.m;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public int getNumericModifiers() {
        return this.t;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.s;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.o;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.p;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.q;
        return charSequence != null ? charSequence : this.p;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.A;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.F & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.F & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.F & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.F & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.u = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.F = (z ? 1 : 0) | (this.F & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.F = (z ? 2 : 0) | (this.F & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.F = (z ? 16 : 0) | (this.F & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.w = drawable;
        c();
        return this;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.B = colorStateList;
        this.D = true;
        c();
        return this;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.C = mode;
        this.E = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.r = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.s = c;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.y = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.s = c;
        this.u = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.p = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.q = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        this.F = (this.F & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.u = Character.toLowerCase(c);
        this.v = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public aw2 setContentDescription(CharSequence charSequence) {
        this.z = charSequence;
        return this;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.s = c;
        this.t = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.p = this.x.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public aw2 setTooltipText(CharSequence charSequence) {
        this.A = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.w = i80.e(this.x, i);
        c();
        return this;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.s = c;
        this.t = KeyEvent.normalizeMetaState(i);
        this.u = Character.toLowerCase(c2);
        this.v = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // defpackage.aw2, android.view.MenuItem
    public void setShowAsAction(int i) {
    }
}
