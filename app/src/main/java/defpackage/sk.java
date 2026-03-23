package defpackage;

import java.io.Serializable;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class sk implements wd2 {
    @Override // defpackage.wd2
    public Object a(String str) {
        return Settings.f(str);
    }

    @Override // defpackage.wd2
    public boolean b(String str, Serializable serializable) {
        return Settings.q(str, serializable);
    }

    @Override // defpackage.wd2
    public int getInt(String str, int i) {
        return Settings.c(str, i);
    }

    @Override // defpackage.wd2
    public long getLong(String str, long j) {
        return Settings.d(str, j);
    }

    @Override // defpackage.wd2
    public String getString(String str, String str2) {
        return Settings.i(str, str2);
    }

    @Override // defpackage.wd2
    public boolean putInt(String str, int i) {
        return Settings.o(str, i);
    }

    @Override // defpackage.wd2
    public boolean putLong(String str, long j) {
        return Settings.p(str, j);
    }

    @Override // defpackage.wd2
    public boolean putString(String str, String str2) {
        return Settings.r(str, str2);
    }
}
