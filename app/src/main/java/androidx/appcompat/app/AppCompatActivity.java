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
import defpackage.d81;
import defpackage.i6;
import defpackage.ln2;
import defpackage.m2;
import defpackage.mq1;
import defpackage.p82;
import defpackage.ql1;
import defpackage.s2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements i6, ln2.a {
    private androidx.appcompat.app.b M;
    private Resources N;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements p82.b {
        a() {
        }

        @Override // p82.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            AppCompatActivity.this.g0().C(bundle);
            return bundle;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements mq1 {
        b() {
        }

        @Override // defpackage.mq1
        public void a(Context context) {
            androidx.appcompat.app.b g0 = AppCompatActivity.this.g0();
            g0.u();
            g0.y(AppCompatActivity.this.u().a("androidx:appcompat"));
        }
    }

    public AppCompatActivity() {
        i0();
    }

    private void i0() {
        u().c("androidx:appcompat", new a());
        M(new b());
    }

    private boolean p0(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Q();
        g0().e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(g0().i(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar h0 = h0();
        if (getWindow().hasFeature(0)) {
            if (h0 == null || !h0.f()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // defpackage.i6
    public m2 d(m2.a aVar) {
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar h0 = h0();
        if (keyCode == 82 && h0 != null && h0.o(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public View findViewById(int i) {
        return g0().l(i);
    }

    public androidx.appcompat.app.b g0() {
        if (this.M == null) {
            this.M = androidx.appcompat.app.b.j(this, this);
        }
        return this.M;
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return g0().r();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.N == null && g0.c()) {
            this.N = new g0(this, super.getResources());
        }
        Resources resources = this.N;
        return resources == null ? super.getResources() : resources;
    }

    public ActionBar h0() {
        return g0().t();
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        g0().v();
    }

    public void j0(ln2 ln2Var) {
        ln2Var.h(this);
    }

    public boolean o0() {
        Intent q = q();
        if (q == null) {
            return false;
        }
        if (!s0(q)) {
            q0(q);
            return true;
        }
        ln2 k = ln2.k(this);
        j0(k);
        m0(k);
        k.o();
        try {
            s2.q(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g0().x(configuration);
        if (this.N != null) {
            this.N.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        n0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        g0().z();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (p0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        ActionBar h0 = h0();
        if (menuItem.getItemId() != 16908332 || h0 == null || (h0.i() & 4) == 0) {
            return false;
        }
        return o0();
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
        g0().A(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        g0().B();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        g0().D();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        g0().E();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        g0().O(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar h0 = h0();
        if (getWindow().hasFeature(0)) {
            if (h0 == null || !h0.p()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // ln2.a
    public Intent q() {
        return ql1.a(this);
    }

    public void q0(Intent intent) {
        ql1.e(this, intent);
    }

    public boolean r0(int i) {
        return g0().H(i);
    }

    public boolean s0(Intent intent) {
        return ql1.f(this, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        Q();
        g0().I(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        g0().N(i);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        Q();
        g0().J(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Q();
        g0().K(view, layoutParams);
    }

    public void n0() {
    }

    @Override // defpackage.i6
    public void g(m2 m2Var) {
    }

    @Override // defpackage.i6
    public void h(m2 m2Var) {
    }

    protected void k0(d81 d81Var) {
    }

    protected void l0(int i) {
    }

    public void m0(ln2 ln2Var) {
    }
}
