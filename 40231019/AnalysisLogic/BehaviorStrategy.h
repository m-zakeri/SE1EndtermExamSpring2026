#pragma once

#include "DetectionStrategy.h"

class BehaviorStrategy : public DetectionStrategy
{
public:
    bool Detect() override;
};