#pragma once

#include "DetectionStrategy.h"

class SignatureStrategy : public DetectionStrategy
{
public:
    bool Detect() override;
};