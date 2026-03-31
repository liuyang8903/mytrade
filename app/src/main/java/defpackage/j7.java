package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class j7 implements s63 {
    @Override // defpackage.s63
    public String a() {
        return fd1.k();
    }

    @Override // defpackage.s63
    public List b() {
        return Arrays.asList(fd1.b);
    }

    @Override // defpackage.s63
    public String c() {
        return Settings.i("UI.Language", null);
    }

    @Override // defpackage.s63
    public String d(Locale locale, Locale locale2) {
        return fd1.e(locale, locale2);
    }

    @Override // defpackage.s63
    public Locale getDefault() {
        return fd1.c();
    }

    @Override // defpackage.s63
    public String getDisplayName(Locale locale) {
        return fd1.d(locale);
    }
}
