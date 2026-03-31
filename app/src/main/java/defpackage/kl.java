package defpackage;

import java.io.Serializable;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class kl implements yo2 {
    @Override // defpackage.yo2
    public Object a(String str) {
        return Settings.f(str);
    }

    @Override // defpackage.yo2
    public boolean b(String str, Serializable serializable) {
        return Settings.q(str, serializable);
    }

    @Override // defpackage.yo2
    public int getInt(String str, int i) {
        return Settings.c(str, i);
    }

    @Override // defpackage.yo2
    public long getLong(String str, long j) {
        return Settings.d(str, j);
    }

    @Override // defpackage.yo2
    public String getString(String str, String str2) {
        return Settings.i(str, str2);
    }

    @Override // defpackage.yo2
    public boolean putInt(String str, int i) {
        return Settings.o(str, i);
    }

    @Override // defpackage.yo2
    public boolean putLong(String str, long j) {
        return Settings.p(str, j);
    }

    @Override // defpackage.yo2
    public boolean putString(String str, String str2) {
        return Settings.r(str, str2);
    }
}
