package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class tw1 {
    private SharedPreferences a;

    public tw1(Context context) {
        this.a = context.getApplicationContext().getSharedPreferences("finteza", 0);
    }

    private boolean a(String str, boolean z) {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences == null ? z : sharedPreferences.getBoolean(str, z);
    }

    private long c(String str, long j) {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences == null ? j : sharedPreferences.getLong(str, j);
    }

    private String d(String str) {
        return this.a.getString(str, null);
    }

    private void l(String str, String str2) {
        this.a.edit().putString(str, str2).apply();
    }

    public long b() {
        return c("first_visit_date", 0L);
    }

    public String e() {
        return d("fz_uniq");
    }

    public boolean f() {
        return d("fz_uniq") != null;
    }

    public boolean g() {
        return a("HasInstallRefererChecked", false);
    }

    public boolean h() {
        return a("HasLabelsChecked", false);
    }

    public boolean i() {
        return a("fz_uniq_confirmed", false);
    }

    public void j(String str, boolean z) {
        this.a.edit().putBoolean(str, z).apply();
    }

    public boolean k(String str, long j) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null) {
            return false;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putLong(str, j);
        return edit.commit();
    }

    public void m(long j) {
        k("first_visit_date", j);
    }

    public void n() {
        j("HasInstallRefererChecked", true);
    }

    public void o() {
        j("HasLabelsChecked", true);
    }

    public void p(String str, boolean z) {
        l("fz_uniq", str);
        j("fz_uniq_confirmed", z);
    }
}
