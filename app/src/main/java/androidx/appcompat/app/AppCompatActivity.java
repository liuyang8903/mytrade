package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.g0;
import androidx.fragment.app.FragmentActivity;
import defpackage.f2;
import defpackage.fj2;
import defpackage.gd1;
import defpackage.i6;
import defpackage.l2;
import defpackage.ny1;
import defpackage.oz2;
import defpackage.yr1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements i6, oz2.a {
    private androidx.appcompat.app.b M;
    private Resources N;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements fj2.b {
        a() {
        }

        @Override // fj2.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            AppCompatActivity.this.i0().C(bundle);
            return bundle;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements ny1 {
        b() {
        }

        @Override // defpackage.ny1
        public void a(Context context) {
            androidx.appcompat.app.b i0 = AppCompatActivity.this.i0();
            i0.u();
            i0.y(AppCompatActivity.this.u().a("androidx:appcompat"));
        }
    }

    public AppCompatActivity() {
        k0();
    }

    private void k0() {
        u().c("androidx:appcompat", new a());
        O(new b());
    }

    private boolean r0(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        S();
        i0().e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(i0().i(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar j0 = j0();
        if (getWindow().hasFeature(0)) {
            if (j0 == null || !j0.f()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // defpackage.i6
    public f2 d(f2.a aVar) {
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar j0 = j0();
        if (keyCode == 82 && j0 != null && j0.o(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public View findViewById(int i) {
        return i0().l(i);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return i0().r();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.N == null && g0.c()) {
            this.N = new g0(this, super.getResources());
        }
        Resources resources = this.N;
        return resources == null ? super.getResources() : resources;
    }

    public androidx.appcompat.app.b i0() {
        if (this.M == null) {
            this.M = androidx.appcompat.app.b.j(this, this);
        }
        return this.M;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        i0().v();
    }

    public ActionBar j0() {
        return i0().t();
    }

    public void l0(oz2 oz2Var) {
        oz2Var.f(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i0().x(configuration);
        if (this.N != null) {
            this.N.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        p0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        i0().z();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (r0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        ActionBar j0 = j0();
        if (menuItem.getItemId() != 16908332 || j0 == null || (j0.i() & 4) == 0) {
            return false;
        }
        return q0();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        i0().A(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        i0().B();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        i0().D();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        i0().E();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        i0().O(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar j0 = j0();
        if (getWindow().hasFeature(0)) {
            if (j0 == null || !j0.p()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // oz2.a
    public Intent q() {
        return yr1.a(this);
    }

    public boolean q0() {
        Intent q = q();
        if (q == null) {
            return false;
        }
        if (!t0(q)) {
            s0(q);
            return true;
        }
        oz2 i = oz2.i(this);
        l0(i);
        o0(i);
        i.n();
        try {
            l2.o(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    public void s0(Intent intent) {
        yr1.e(this, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        S();
        i0().I(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        i0().N(i);
    }

    public boolean t0(Intent intent) {
        return yr1.f(this, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        S();
        i0().J(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        S();
        i0().K(view, layoutParams);
    }

    public void p0() {
    }

    @Override // defpackage.i6
    public void g(f2 f2Var) {
    }

    @Override // defpackage.i6
    public void h(f2 f2Var) {
    }

    protected void m0(gd1 gd1Var) {
    }

    protected void n0(int i) {
    }

    public void o0(oz2 oz2Var) {
    }
}
