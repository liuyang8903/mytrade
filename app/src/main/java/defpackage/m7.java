package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class m7 implements kt2 {
    @Override // defpackage.kt2
    public String a() {
        return c81.k();
    }

    @Override // defpackage.kt2
    public List b() {
        return Arrays.asList(c81.b);
    }

    @Override // defpackage.kt2
    public String c() {
        return Settings.i("UI.Language", null);
    }

    @Override // defpackage.kt2
    public String d(Locale locale, Locale locale2) {
        return c81.e(locale, locale2);
    }

    @Override // defpackage.kt2
    public Locale getDefault() {
        return c81.c();
    }

    @Override // defpackage.kt2
    public String getDisplayName(Locale locale) {
        return c81.d(locale);
    }
}
