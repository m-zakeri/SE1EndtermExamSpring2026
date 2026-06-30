#pragma once

class DetectionStrategy
{
public:
    virtual bool Detect() = 0;
    virtual ~DetectionStrategy() = default;
};