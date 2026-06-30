#include "../AnalysisLogic/BehaviorAnalyzer.h"
#include <cassert>

int main()
{
    BehaviorAnalyzer analyzer;

    bool result = analyzer.AnalyzeBehavior();

    assert(result == false);

    return 0;
}