package defpackage;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class nd2 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final wh1 e(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new yh1(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wh1 f(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new yh1(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e61 g(MatchResult matchResult) {
        return jc2.j(matchResult.start(), matchResult.end());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e61 h(MatchResult matchResult, int i) {
        return jc2.j(matchResult.start(i), matchResult.end(i));
    }
}
