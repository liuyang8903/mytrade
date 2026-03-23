package defpackage;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class v32 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final pc1 e(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new rc1(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pc1 f(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new rc1(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t11 g(MatchResult matchResult) {
        return z22.i(matchResult.start(), matchResult.end());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t11 h(MatchResult matchResult, int i) {
        return z22.i(matchResult.start(i), matchResult.end(i));
    }
}
